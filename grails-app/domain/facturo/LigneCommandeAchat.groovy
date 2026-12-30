package facturo

class LigneCommandeAchat {

    Produit produit
    Integer quantite
    BigDecimal prixAchatHt
    Integer quantiteRecue
    BigDecimal montantHt
    BigDecimal montantTtc

    static belongsTo = [commandeAchat: CommandeAchat]

    static constraints = {
        produit nullable: false
        quantite min: 1
        prixAchatHt min: 0.0, scale: 2
        quantiteRecue nullable: true, min: 0, bindable: false
        montantHt nullable: true, bindable: false
        montantTtc nullable: true, bindable: false
    }

    static mapping = {
        table 'ligne_commande_achat'
        commandeAchat column: 'commande_achat_id'
        produit fetch: 'join'
        montantHt formula: 'f_montant_achat_ht(quantite, prix_achat_ht)'
        montantTtc formula: 'f_montant_achat_ttc(quantite, prix_achat_ht, (SELECT taux_tva FROM produit WHERE id = produit_id))'
    }
}
