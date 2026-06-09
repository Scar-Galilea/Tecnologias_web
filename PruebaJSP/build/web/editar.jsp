<%-- 
    Document   : editar
    Created on :  
    Author     : cdiaz
--%>
<%@page import="Modelo.Usuario"%>
<%
    Usuario u = (Usuario) request.getAttribute("usuario");
%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Editar</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

    </head>
    <body>
        
        <div class="container">
            <div class="card">
                <div class="card-body">
                    <form action="usuario" method="post" class="row g-4 needs-validation" novalidate>
                        <legend>Editar usuario</legend>
                        <input type="hidden" name="accion" value="actualizar" />
                        <!-- ID oculto -->
                        <input type="hidden" name="id" value="<%= u.getId()%>" />
                        <div class="col-md-4">
                            <label for="validationCustom01" class="form-label" >Nombre</label>
                            <input type="text" class="form-control" name="nombre" value="<%= u.getNombre()%>"  required>
                            <div class="valid-feedback">
                            </div>
                        </div>
                        <div class="col-md-8">

                        </div>
                        <div class="col-md-4">
                            <label for="validationCustomUsername" class="form-label">Username</label>
                            <div class="input-group has-validation">
                                <span class="input-group-text" id="inputGroupPrepend">@</span>
                                <input type="email" class="form-control" value="<%= u.getEmail()%>" name="email" aria-describedby="inputGroupPrepend" required>
                                <div class="invalid-feedback">
                                    Ingresa correo.
                                </div>
                            </div>
                        </div>
                        <div class="col-12">
                            <button class="btn btn-primary" type="submit">Actualizar</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
