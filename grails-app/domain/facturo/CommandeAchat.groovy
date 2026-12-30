package facturo

class CommandeAchat {

    String numero
    Fournisseur fournisseur
    Date dateCommande = new Date()
    Date dateLivraisonPrevue
    StatutCommande statut = StatutCommande.BROUILLON
    Date dateReception

    static hasMany = [lignes: LigneCommandeAchat]
    static transients = ['modifiable']

    static constraints = {
        numero nullable: true, unique: true, maxSize: 20, bindable: false
        fournisseur nullable: false
        dateCommande bindable: false
        dateLivraisonPrevue nullable: true, bindable: false
        statut bindable: false
        dateReception nullable: true, bindable: false
    }

    static mapping = {
        table 'commande_achat'
        dateCommande type: 'date'
        dateLivraisonPrevue type: 'date'
        statut enumType: 'string'
        lignes cascade: 'all-delete-orphan', sort: 'id'
        fournisseur fetch: 'join'
    }

    boolean isModifiable() { statut == StatutCommande.BROUILLON }
}
