package facturo

import grails.gorm.transactions.Transactional

@Transactional
class CommandeAchatService {

    @Transactional(readOnly = true)
    List<CommandeAchat> lister() {
        CommandeTotaux.list(sort: 'dateCommande', order: 'desc')
    }

    CommandeAchat creerBrouillon(Long fournisseurId) {
        Fournisseur fournisseur = Fournisseur.get(fournisseurId)
        if (!fournisseur?.actif) {
            throw new IllegalArgumentException("Fournisseur inconnu ou inactif : ${fournisseurId}")
        }
        new CommandeAchat(fournisseur: fournisseur).save(failOnError: true)
    }

    LigneCommandeAchat ajouterLigne(Long commandeId, Long produitId, Integer quantite, BigDecimal prixAchatHt) {
        CommandeAchat commande = chargerModifiable(commandeId)
        if (!quantite || quantite < 1) {
            throw new IllegalArgumentException('La quantité doit être supérieure à zéro')
        }
        if (prixAchatHt == null || prixAchatHt < 0) {
            throw new IllegalArgumentException("Le prix d'achat HT ne peut pas être négatif")
        }
        Produit produit = Produit.get(produitId)
        if (!produit) {
            throw new IllegalArgumentException("Produit inconnu : ${produitId}")
        }
        if (produit.fournisseur?.id != commande.fournisseur.id) {
            throw new IllegalArgumentException('Le produit ne provient pas du fournisseur de la commande')
        }

        LigneCommandeAchat ligne = commande.lignes.find { it.produit.id == produit.id }
        if (ligne) {
            ligne.quantite += quantite
        } else {
            ligne = new LigneCommandeAchat(produit: produit, quantite: quantite, prixAchatHt: prixAchatHt)
            commande.addToLignes(ligne)
        }
        commande.save(failOnError: true)
        ligne
    }

    void supprimerLigne(Long commandeId, Long ligneId) {
        CommandeAchat commande = chargerModifiable(commandeId)
        LigneCommandeAchat ligne = commande.lignes.find { it.id == ligneId }
        if (ligne) {
            commande.removeFromLignes(ligne)
            commande.save(failOnError: true)
        }
    }

    void supprimer(Long commandeId) {
        CommandeAchat commande = chargerModifiable(commandeId)
        commande.delete(flush: true)
    }

    @Transactional(readOnly = true)
    CommandeAchat detail(Long id) {
        CommandeAchat.findById(id, [fetch: [lignes: 'join', fournisseur: 'join']])
    }

    @Transactional(readOnly = true)
    CommandeTotaux totaux(Long id) {
        CommandeTotaux.get(id)
    }

    @Transactional(readOnly = true)
    List<Produit> produitsDuFournisseur(Long commandeId) {
        CommandeAchat commande = CommandeAchat.get(commandeId)
        commande ? Produit.findAllByFournisseur(commande.fournisseur, [sort: 'libelle', order: 'asc']) : []
    }

    private CommandeAchat chargerModifiable(Long commandeId) {
        CommandeAchat commande = CommandeAchat.get(commandeId)
        if (!commande) {
            throw new IllegalArgumentException("Commande inconnue : ${commandeId}")
        }
        if (!commande.modifiable) {
            throw new CommandeNonModifiableException(commandeId)
        }
        commande
    }
}
