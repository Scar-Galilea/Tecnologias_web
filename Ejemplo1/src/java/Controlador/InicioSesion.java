/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Modelo.Usuario;
import ModeloDao.UsuarioDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


/**
 *
 * @author UNSIJ
 */
@WebServlet("/login")
public class InicioSesion extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String usuario = request.getParameter("correo");
        String password = request.getParameter("contrasenia");
        
        if (usuario == null || usuario.trim().isEmpty()
            || password == null || password.trim().isEmpty()){
            response.sendRedirect("index.jsp?error=campos");
            return;
        }
        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = dao.ValidarUsuario(usuario,password);
        if(u != null){
            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", u);
            session.setMaxInactiveInterval(1800);
            response.sendRedirect("editarPerfil.jsp");   
        }
        else{
            response.sendRedirect("index.jsp?error=campos");
        }
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
