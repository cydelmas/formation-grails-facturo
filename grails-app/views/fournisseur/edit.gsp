<html>
<head>
    <meta name="layout" content="main"/>
    <title><g:message code="fournisseur.modifier" args="[fournisseur.code]"/></title>
</head>
<body>
<h1><g:message code="fournisseur.modifier" args="[fournisseur.code]"/></h1>
<g:form action="update" id="${fournisseur.id}" method="PUT">
    <g:hiddenField name="version" value="${fournisseur.version}"/>
    <g:render template="form" model="[fournisseur: fournisseur]"/>
    <g:submitButton class="btn btn-primary" name="enregistrer" value="${message(code: 'bouton.enregistrer')}"/>
    <g:link class="btn btn-link" action="show" id="${fournisseur.id}"><g:message code="bouton.annuler"/></g:link>
</g:form>
</body>
</html>