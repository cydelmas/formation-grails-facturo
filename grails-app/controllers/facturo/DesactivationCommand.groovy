package facturo

import grails.validation.Validateable

class DesactivationCommand implements Validateable {

    Long fournisseurId
    String motif

    static constraints = {
        fournisseurId nullable: false
        motif         blank: false, size: 10..200
    }
}