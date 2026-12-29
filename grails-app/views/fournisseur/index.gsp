<html>
<head>
    <meta name="layout" content="main"/>
    <title><g:message code="fournisseur.liste.titre"/></title>
</head>
<body>
<h1><g:message code="fournisseur.liste.titre"/></h1>
<g:if test="${fournisseurs}">
    <table class="table table-sm">
        <thead>
        <tr>
            <th><g:message code="fournisseur.code"/></th>
            <th><g:message code="fournisseur.raisonSociale"/></th>
            <th><g:message code="fournisseur.email"/></th>
            <th><g:message code="fournisseur.delaiLivraisonJours"/></th>
        </tr>
        </thead>
        <tbody>
        <g:each in="${fournisseurs}" var="fournisseur">
            <tr>
                <td><g:link action="show" id="${fournisseur.id}">${fournisseur.code}</g:link></td>
                <td>${fournisseur.raisonSociale}</td>
                <td>${fournisseur.email ?: g.message(code: 'fournisseur.email.absent')}</td>
                <td>${fournisseur.delaiLivraisonJours}</td>
            </tr>
        </g:each>
        </tbody>
    </table>
</g:if>
<g:else><p><g:message code="fournisseur.liste.vide"/></p></g:else>
</body>
</html>