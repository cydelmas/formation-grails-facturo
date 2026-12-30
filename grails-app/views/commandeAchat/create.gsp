<html>
<head><meta name="layout" content="main"/><title>Nouvelle commande d'achat</title></head>
<body><h1>Nouvelle commande d'achat</h1>
<g:form action="save" method="POST" class="form-inline">
<g:select class="form-control mr-2" name="fournisseurId" from="${fournisseurs}" optionKey="id" optionValue="raisonSociale"/>
<g:submitButton class="btn btn-primary" name="creer" value="Créer"/>
</g:form></body></html>
