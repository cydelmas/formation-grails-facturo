<html>
<head>
    <meta name="layout" content="main"/>
    <title>${fournisseur.raisonSociale}</title>
</head>
<body>
<h1>${fournisseur.raisonSociale} <small class="text-muted">${fournisseur.code}</small></h1>
<p>
    <g:link class="btn btn-secondary" action="edit" id="${fournisseur.id}"><g:message code="bouton.modifier"/></g:link>
    <g:if test="${fournisseur.actif}">
        <g:form action="desactiver" class="d-inline">
            <g:hiddenField name="fournisseurId" value="${fournisseur.id}"/>
            <g:textField name="motif" placeholder="${message(code: 'fournisseur.motif.placeholder')}"/>
            <g:submitButton class="btn btn-warning" name="desactiver" value="${message(code: 'fournisseur.desactiver')}"/>
        </g:form>
    </g:if>
</p>
<dl class="row">
    <dt class="col-sm-3"><g:message code="fournisseur.siret"/></dt>
    <dd class="col-sm-9">${fournisseur.siret}</dd>
    <dt class="col-sm-3"><g:message code="fournisseur.email"/></dt>
    <dd class="col-sm-9">${fournisseur.email ?: g.message(code: 'fournisseur.email.absent')}</dd>
    <dt class="col-sm-3"><g:message code="fournisseur.delaiLivraisonJours"/></dt>
    <dd class="col-sm-9">${fournisseur.delaiLivraisonJours}</dd>
    <dt class="col-sm-3"><g:message code="fournisseur.produits.rupture"/></dt>
    <dd class="col-sm-9">${produitsEnRupture}</dd>
</dl>

<h2 class="h4 mt-4"><g:message code="fournisseur.produits.titre"/></h2>
<g:if test="${produits}">
    <table class="table table-sm">
        <thead>
        <tr>
            <th><g:message code="produit.reference"/></th>
            <th><g:message code="produit.libelle"/></th>
            <th class="text-right"><g:message code="produit.stock"/></th>
        </tr>
        </thead>
        <tbody>
        <g:each in="${produits}" var="produit">
            <tr>
                <td>${produit.reference}</td>
                <td>${produit.libelle}</td>
                <td class="text-right">${produit.stock}</td>
            </tr>
        </g:each>
        </tbody>
    </table>
</g:if>
<g:else><p><g:message code="fournisseur.produits.vide"/></p></g:else>
</body>
</html>