package facturo

import static org.springframework.http.HttpStatus.NOT_FOUND
import grails.validation.ValidationException
import org.hibernate.StaleObjectStateException

class FournisseurController {

    FournisseurService fournisseurService

    static allowedMethods = [save: 'POST', update: 'PUT', desactiver: 'POST']

    def index() {
        [fournisseurs: Fournisseur.findAllByActif(true, [sort: 'raisonSociale', order: 'asc'])]
    }

    def show(Long id) {
        Fournisseur fournisseur = Fournisseur.get(id)
        if (!fournisseur) {
            notFound()
            return
        }

        [fournisseur: fournisseur,
         produits: Produit.findAllByFournisseur(fournisseur, [sort: 'libelle', order: 'asc']),
         produitsEnRupture: Produit.countByFournisseurAndStock(fournisseur, 0)]
    }

    def create() {
        [fournisseur: new Fournisseur(delaiLivraisonJours: 7)]
    }

    def save() {
        Fournisseur fournisseur = new Fournisseur()
        bindData(fournisseur, params, ['include': ['code', 'raisonSociale', 'siret', 'email', 'delaiLivraisonJours']])
        try {
            fournisseurService.save(fournisseur)
        } catch (ValidationException e) {
            render view: 'create', model: [fournisseur: fournisseur]
            return
        }
        flash.message = message(code: 'fournisseur.cree', args: [fournisseur.code])
        redirect action: 'show', id: fournisseur.id
    }

    def edit(Long id) {
        Fournisseur fournisseur = fournisseurService.get(id)
        if (!fournisseur) {
            notFound()
            return
        }
        [fournisseur: fournisseur]
    }

    def update(Long id) {
        Fournisseur fournisseur = fournisseurService.get(id)
        if (!fournisseur) {
            notFound()
            return
        }
        if (params.version == null || params.version.toLong() != fournisseur.version) {
            flash.erreur = message(code: 'fournisseur.modifie.par.ailleurs')
            redirect action: 'edit', id: id
            return
        }
        bindData(fournisseur, params, ['include': ['code', 'raisonSociale', 'siret', 'email', 'delaiLivraisonJours']])
        try {
            fournisseurService.save(fournisseur)
        } catch (ValidationException e) {
            render view: 'edit', model: [fournisseur: fournisseur]
            return
        } catch (StaleObjectStateException e) {
            flash.erreur = message(code: 'fournisseur.modifie.par.ailleurs')
            redirect action: 'edit', id: id
            return
        }
        flash.message = message(code: 'fournisseur.modifie', args: [fournisseur.code])
        redirect action: 'show', id: fournisseur.id
    }

    def desactiver(DesactivationCommand command) {
        if (command.hasErrors()) {
            flash.erreur = message(code: 'fournisseur.desactivation.invalide')
            redirect action: 'show', id: command.fournisseurId
            return
        }
        Fournisseur fournisseur = fournisseurService.get(command.fournisseurId)
        if (!fournisseur) {
            notFound()
            return
        }
        fournisseur.actif = false
        fournisseur.motifDesactivation = command.motif
        fournisseurService.save(fournisseur)
        flash.message = message(code: 'fournisseur.desactive', args: [fournisseur.code])
        redirect action: 'index'
    }

    protected void notFound() {
        render status: NOT_FOUND, view: '/notFound'
    }
}