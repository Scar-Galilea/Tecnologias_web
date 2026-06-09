<%-- 
    Document   : index
    Created on : 21 abr 2026, 3:38:49 a.m.
    Author     : cdiaz
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Modelo.Usuario"%>
<%@page import="java.util.List" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    </head>
    <body>
        <h1>Hello World!</h1> <%= new java.util.Date()%>

        <%
            if (request.getAttribute("lista") == null) {
                response.sendRedirect("usuario?accion=listar");
            }
        %>

        <%
            List<Usuario> lista = (List<Usuario>) request.getAttribute("lista");
        %>
        <div class="container">
            <h2>Lista de Usuarios</h2>
            <div class="card">
                <div class="card-body">
                    <a href="usuario.jsp">Nuevo Usuario</a> 
                </div>
            </div>
            <div class="card">
                <div class="card-body">
                    <table class="table table-striped">

                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Email</th>
                            <th>Acciones</th>
                        </tr>
                        <%
                            if (lista != null) {
                                for (Usuario u : lista) {
                        %>
                        <tr>
                            <td><%= u.getId()%></td>
                            <td><%= u.getNombre()%></td>
                            <td><%= u.getEmail()%></td>
                            <td>

                                <a class="link-success" href="usuario?accion=editar&id=<%= u.getId()%>">Editar</a>
                                <a class="link-danger" href="usuario?accion=eliminar&id=<%= u.getId()%>">Eliminar</a>
                            </td>
                        </tr>
                        <%
                                }
                            }
                        %>
                    </table>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </body>
</html>
