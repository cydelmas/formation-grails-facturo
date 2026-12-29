package facturo

import spock.lang.Specification

class DesactivationCommandSpec extends Specification {

    void "un motif de désactivation doit contenir entre 10 et 200 caractères"() {
        expect:
        new DesactivationCommand(fournisseurId: 2, motif: 'Changement de stratégie').validate(['motif'])
        !new DesactivationCommand(fournisseurId: 2, motif: 'Court').validate(['motif'])
        !new DesactivationCommand(fournisseurId: 2, motif: 'x' * 201).validate(['motif'])
        !new DesactivationCommand(fournisseurId: 2, motif: '').validate(['motif'])
    }
}