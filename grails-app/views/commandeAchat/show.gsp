<html>
<head><meta name="layout" content="main"/><title>Commande d'achat</title></head>
<body>
<h1>Commande ${commande.numero ?: '#' + commande.id} — ${commande.statut}</h1>
<p>Fournisseur : ${commande.fournisseur.raisonSociale} · Date : <g:formatDate date="${commande.dateCommande}" format="dd/MM/yyyy"/></p>
<table class="table table-sm"><thead><tr><th>Référence</th><th>Produit</th><th>Qté</th><th>Prix achat HT</th><th>Montant HT</th><th>Montant TTC</th><th></th></tr></thead>
<tbody><g:render template="ligne" collection="${commande.lignes}" var="ligne" model="[modifiable: commande.modifiable]"/></tbody></table>
<p class="text-right">Total HT : <fac:montant valeur="${totaux.totalHt}"/> · TVA : <fac:montant valeur="${totaux.totalTva}"/> · Total TTC : <fac:montant valeur="${totaux.totalTtc}"/></p>
<g:if test="${commande.modifiable}">
<g:form action="ajouterLigne" id="${commande.id}" class="form-inline mb-3">
<g:select class="form-control mr-2" name="produitId" from="${produits}" optionKey="id" optionValue="${{ it.libelle }}"/>
<g:field type="number" class="form-control mr-2" name="quantite" min="1" value="1"/>
<g:field type="number" class="form-control mr-2" name="prixAchatHt" min="0" step="0.01" value="0"/>
<g:submitButton class="btn btn-secondary" name="ajouter" value="Ajouter la ligne"/>
</g:form>
<g:form action="delete" id="${commande.id}"><g:submitButton class="btn btn-outline-danger" name="supprimer" value="Supprimer"/></g:form>
</g:if>
</body></html>
