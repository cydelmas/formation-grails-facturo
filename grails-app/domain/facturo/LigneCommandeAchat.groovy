package facturo

class LigneCommandeAchat {

    Produit produit
    Integer quantite
    BigDecimal prixAchatHt
    Integer quantiteRecue

    static belongsTo = [commandeAchat: CommandeAchat]

    static constraints = {
        produit nullable: false
        quantite min: 1
        prixAchatHt min: 0.0, scale: 2
        quantiteRecue nullable: true, min: 0, bindable: false
    }

    static mapping = {
        table 'ligne_commande_achat'
        commandeAchat column: 'commande_achat_id'
        produit fetch: 'join'
    }
}
