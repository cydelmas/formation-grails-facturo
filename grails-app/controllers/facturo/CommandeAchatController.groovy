package facturo

import grails.validation.ValidationException

import static org.springframework.http.HttpStatus.NOT_FOUND

class CommandeAchatController {

    CommandeAchatService commandeAchatService

    static allowedMethods = [save: 'POST', ajouterLigne: 'POST', supprimerLigne: 'POST', delete: 'POST']

    def index() {
        [commandes: commandeAchatService.lister()]
    }

    def create() {
        [fournisseurs: Fournisseur.findAllByActif(true, [sort: 'raisonSociale', order: 'asc'])]
    }

    def save(Long fournisseurId) {
        try {
            CommandeAchat commande = commandeAchatService.creerBrouillon(fournisseurId)
            flash.message = message(code: 'commande.creee')
            redirect action: 'show', id: commande.id
        } catch (IllegalArgumentException e) {
            flash.erreur = message(code: 'commande.fournisseur.invalide')
            redirect action: 'create'
        }
    }

    def show(Long id) {
        CommandeAchat commande = commandeAchatService.detail(id)
        if (!commande) {
            render status: NOT_FOUND, view: '/notFound'
            return
        }
        [commande: commande, totaux: commandeAchatService.totaux(id), produits: commande.modifiable ? commandeAchatService.produitsDuFournisseur(id) : []]
    }

    def ajouterLigne(Long id, Long produitId, Integer quantite, BigDecimal prixAchatHt) {
        try {
            commandeAchatService.ajouterLigne(id, produitId, quantite, prixAchatHt)
            flash.message = message(code: 'commande.ligne.ajoutee')
        } catch (ValidationException | IllegalArgumentException e) {
            flash.erreur = message(code: 'commande.ligne.invalide')
        } catch (CommandeNonModifiableException e) {
            flash.erreur = message(code: 'commande.non.modifiable', args: [id])
        }
        redirect action: 'show', id: id
    }

    def supprimerLigne(Long id, Long ligneId) {
        try {
            commandeAchatService.supprimerLigne(id, ligneId)
            flash.message = message(code: 'commande.ligne.supprimee')
        } catch (CommandeNonModifiableException e) {
            flash.erreur = message(code: 'commande.non.modifiable', args: [id])
        }
        redirect action: 'show', id: id
    }

    def delete(Long id) {
        try {
            commandeAchatService.supprimer(id)
            flash.message = message(code: 'commande.supprimee')
            redirect action: 'index'
        } catch (CommandeNonModifiableException e) {
            flash.erreur = message(code: 'commande.non.modifiable', args: [id])
            redirect action: 'show', id: id
        }
    }
}
