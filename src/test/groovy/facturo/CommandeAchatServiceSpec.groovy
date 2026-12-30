package facturo

import grails.testing.gorm.DataTest
import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

class CommandeAchatServiceSpec extends Specification implements ServiceUnitTest<CommandeAchatService>, DataTest {

    Fournisseur fournisseur
    Produit produit

    void setupSpec() {
        mockDomains Fournisseur, Produit, CommandeAchat, LigneCommandeAchat
    }

    void setup() {
        fournisseur = new Fournisseur(code: 'F-TEST', raisonSociale: 'Test', siret: '54756834567143').save(failOnError: true)
        produit = new Produit(reference: 'TEST', libelle: 'Produit test', prixUnitaireHt: 10, fournisseur: fournisseur).save(failOnError: true)
    }

    void "crée une commande pour un fournisseur actif"() {
        expect:
        service.creerBrouillon(fournisseur.id).fournisseur == fournisseur
    }

    void "cumule la quantité d'un produit déjà présent"() {
        given:
        CommandeAchat commande = service.creerBrouillon(fournisseur.id)

        when:
        service.ajouterLigne(commande.id, produit.id, 2, 3.10)
        service.ajouterLigne(commande.id, produit.id, 5, 3.10)

        then:
        commande.lignes.size() == 1
        commande.lignes.first().quantite == 7
    }

    void "refuse une commande envoyée"() {
        given:
        CommandeAchat commande = service.creerBrouillon(fournisseur.id)
        commande.statut = StatutCommande.ENVOYEE
        commande.save(flush: true)

        when:
        service.ajouterLigne(commande.id, produit.id, 1, 3.10)

        then:
        thrown(CommandeNonModifiableException)
    }

    void "refuse un fournisseur inactif"() {
        given:
        fournisseur.actif = false
        fournisseur.save(flush: true)

        when:
        service.creerBrouillon(fournisseur.id)

        then:
        thrown(IllegalArgumentException)
    }
}
