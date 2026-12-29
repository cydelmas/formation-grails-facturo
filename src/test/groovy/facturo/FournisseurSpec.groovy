package facturo

import grails.testing.gorm.DomainUnitTest
import spock.lang.Specification
import spock.lang.Unroll

class FournisseurSpec extends Specification implements DomainUnitTest<Fournisseur> {

    @Unroll
    void "SIRET '#siret' est valide : #attendu"() {
        expect:
        new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: siret).validate(['siret']) == attendu

        where:
        siret              | attendu
        '54756834567143'   | true
        '13476182522257'   | true
        '54802041817978'   | true
        '73282932000074'   | true
        '54756834567144'   | false
        '12345678901234'   | false
        '1234567890123'    | false
        'ABCDEF12345678'   | false
    }

    void "le délai de livraison est compris entre 1 et 90 jours"() {
        expect:
        new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: '54756834567143', delaiLivraisonJours: 1).validate(['delaiLivraisonJours'])
        new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: '54756834567143', delaiLivraisonJours: 90).validate(['delaiLivraisonJours'])
        !new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: '54756834567143', delaiLivraisonJours: 0).validate(['delaiLivraisonJours'])
        !new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: '54756834567143', delaiLivraisonJours: 91).validate(['delaiLivraisonJours'])
    }
}