<html>
<head><meta name="layout" content="main"/><title>Commandes d'achat</title></head>
<body>
<h1>Commandes d'achat</h1>
<g:link action="create" class="btn btn-primary mb-3">Nouvelle commande</g:link>
<table class="table table-sm">
<thead><tr><th>N°</th><th>Fournisseur</th><th>Date</th><th>Statut</th><th class="text-right">Total HT</th><th class="text-right">Total TTC</th><th></th></tr></thead>
<tbody><g:each in="${commandes}" var="commande">
<tr><td><g:link action="show" id="${commande.id}">${commande.numero ?: '#' + commande.id}</g:link></td>
<td>${commande.fournisseur.raisonSociale}</td><td><g:formatDate date="${commande.dateCommande}" format="dd/MM/yyyy"/></td>
<td>${commande.statut}</td><td class="text-right"><fac:montant valeur="${commande.totalHt}"/></td><td class="text-right"><fac:montant valeur="${commande.totalTtc}"/></td><td>${commande.nbLignes} ligne(s)</td></tr>
</g:each></tbody>
</table>
</body></html>
