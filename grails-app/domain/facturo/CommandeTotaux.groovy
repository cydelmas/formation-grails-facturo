package facturo

/** Projection en lecture seule de v_commande_totaux. */
class CommandeTotaux {

    String numero
    StatutCommande statut
    Date dateCommande
    Date dateLivraisonPrevue
    Date dateReception
    Long fournisseurId
    String raisonSociale
    Integer nbLignes
    BigDecimal totalHt
    BigDecimal totalTtc
    BigDecimal totalTva
    Boolean enRetard

    static constraints = {
        numero nullable: true
    }

    static mapping = {
        table 'v_commande_totaux'
        id column: 'commande_id', generator: 'assigned'
        version false
        dateCommande type: 'date'
        dateLivraisonPrevue type: 'date'
        statut enumType: 'string'
    }

    def beforeInsert() { throw new UnsupportedOperationException('v_commande_totaux est une vue en lecture seule') }
    def beforeUpdate() { throw new UnsupportedOperationException('v_commande_totaux est une vue en lecture seule') }
    def beforeDelete() { throw new UnsupportedOperationException('v_commande_totaux est une vue en lecture seule') }
}
