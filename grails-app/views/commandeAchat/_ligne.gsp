<tr><td>${ligne.produit.reference}</td><td>${ligne.produit.libelle}</td><td>${ligne.quantite}</td><td><fac:montant valeur="${ligne.prixAchatHt}"/></td><td><fac:montant valeur="${ligne.montantHt}"/></td><td><fac:montant valeur="${ligne.montantTtc}"/></td><td>
<g:if test="${modifiable}"><g:form action="supprimerLigne" id="${ligne.commandeAchat.id}" class="d-inline"><g:hiddenField name="ligneId" value="${ligne.id}"/><g:submitButton class="btn btn-sm btn-outline-danger" name="supprimer" value="Supprimer"/></g:form></g:if>
</td></tr>
