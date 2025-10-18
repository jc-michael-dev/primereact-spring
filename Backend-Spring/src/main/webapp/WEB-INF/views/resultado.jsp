<%--
  Created by IntelliJ IDEA.
  User: bmjc_
  Date: 3/6/2024
  Time: 6:27 PM
  To change this template use File | Settings | File Templates.
--%>

<%@include file="cabecera.jspf"%>
<div class="container d-flex justify-content-center">
<div class="card" style="width: 18rem;">
    <div class="card-header">
        El usuario ${clave} tiene los siguentes datos<br>
    </div>
    <ul class="list-group list-group-flush">
        <li class="list-group-item">Contrase&#241;a: ${encontrado.sPassword}</li>
        <li class="list-group-item">Nombre completo: ${encontrado.sNombreCompleto}</li>
        <li class="list-group-item">Tipo: ${encontrado.nTipo}</li>
    </ul>
</div>
</div>
<%@include file="pie.jspf"%>
