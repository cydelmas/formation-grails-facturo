package facturo

/** Fournisseur de produits achetés. Table existante "fournisseur". */
class Fournisseur {

    String code
    String raisonSociale
    String siret
    String email
    Integer delaiLivraisonJours = 7
    Boolean actif = true
    String motifDesactivation
    Date dateCreated

    static constraints = {
        code                blank: false, size: 3..20, matches: /[A-Z0-9-]+/, unique: true
        raisonSociale       blank: false, maxSize: 120
        siret               blank: false, matches: /\d{14}/, unique: true, validator: { value, object ->
            if (!Fournisseur.siretValide(value)) {
                return 'invalide'
            }
        }
        email               nullable: true, email: true, maxSize: 120
        delaiLivraisonJours min: 1, max: 90
        actif               bindable: false
        motifDesactivation  nullable: true, maxSize: 200, bindable: false
        dateCreated         nullable: true, bindable: false
    }

    static mapping = {
        table 'fournisseur'
        dateCreated column: 'date_creation'
        sort 'raisonSociale'
    }

    String toString() { "${code} - ${raisonSociale}" }

    static boolean siretValide(String siret) {
        if (!(siret ==~ /\d{14}/)) {
            return false
        }
        int sum = 0
        siret.reverse().eachWithIndex { String digit, int index ->
            int value = digit as int
            if (index % 2 == 1) {
                value *= 2
                if (value > 9) {
                    value -= 9
                }
            }
            sum += value
        }
        sum % 10 == 0
    }
}