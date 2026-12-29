package facturo

import static org.springframework.http.HttpStatus.NOT_FOUND

class FournisseurController {

    def index() {
        [fournisseurs: Fournisseur.findAllByActif(true, [sort: 'raisonSociale', order: 'asc'])]
    }

    def show(Long id) {
        Fournisseur fournisseur = Fournisseur.get(id)
        if (!fournisseur) {
            notFound()
            return
        }

        [fournisseur: fournisseur,
         produits: Produit.findAllByFournisseur(fournisseur, [sort: 'libelle', order: 'asc']),
         produitsEnRupture: Produit.countByFournisseurAndStock(fournisseur, 0)]
    }

    protected void notFound() {
        render status: NOT_FOUND, view: '/notFound'
    }
}