<g:hasErrors bean="${fournisseur}">
    <ul class="alert alert-danger errors" role="alert">
        <g:eachError bean="${fournisseur}" var="err"><li><g:message error="${err}"/></li></g:eachError>
    </ul>
</g:hasErrors>
<div class="form-group">
    <label for="code"><g:message code="fournisseur.code"/></label>
    <g:textField class="form-control ${hasErrors(bean: fournisseur, field: 'code', 'is-invalid')}" name="code" value="${fournisseur?.code}"/>
</div>
<div class="form-group">
    <label for="raisonSociale"><g:message code="fournisseur.raisonSociale"/></label>
    <g:textField class="form-control ${hasErrors(bean: fournisseur, field: 'raisonSociale', 'is-invalid')}" name="raisonSociale" value="${fournisseur?.raisonSociale}"/>
</div>
<div class="form-group">
    <label for="siret"><g:message code="fournisseur.siret"/></label>
    <g:textField class="form-control ${hasErrors(bean: fournisseur, field: 'siret', 'is-invalid')}" name="siret" value="${fournisseur?.siret}"/>
</div>
<div class="form-group">
    <label for="email"><g:message code="fournisseur.email"/></label>
    <g:field type="email" class="form-control ${hasErrors(bean: fournisseur, field: 'email', 'is-invalid')}" name="email" value="${fournisseur?.email}"/>
</div>
<div class="form-group">
    <label for="delaiLivraisonJours"><g:message code="fournisseur.delaiLivraisonJours"/></label>
    <g:field type="number" min="1" max="90" class="form-control ${hasErrors(bean: fournisseur, field: 'delaiLivraisonJours', 'is-invalid')}" name="delaiLivraisonJours" value="${fournisseur?.delaiLivraisonJours}"/>
</div>