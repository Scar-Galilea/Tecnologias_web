/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Configuracion.Contrasenia;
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
@WebServlet("/EditarContrasenia")
public class EditarContrasenia extends HttpServlet {

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        
        if (sesion == null || sesion.getAttribute("usuario") == null){
            response.sendRedirect("index.jsp");
            return;
        }
        
        try {
            String antigua = request.getParameter("contraseniaAntigua"); 
            String password = request.getParameter("password");         
            String confirmar = request.getParameter("confirmarPassword"); 

            if(!password.equals(confirmar)){
                response.sendRedirect("editarPerfil.jsp?errorpass=1");
                return;
            }
            Usuario usuario = (Usuario) sesion.getAttribute("usuario");

            UsuarioDAO dao = new UsuarioDAO();
            Usuario usuarioBD = dao.obtenerPorId(usuario.getId()); 
            boolean antiguaCorrecta = Configuracion.Contrasenia.verificarPassword(antigua, usuarioBD.getContrasenia());
            if(!antiguaCorrecta) {
                response.sendRedirect("editarPerfil.jsp?errorpass=1"); 
                return;
            }
            String hash = Contrasenia.hashPassword(password);
            boolean actualizado = dao.actualizarPassword(usuario.getId(), hash);
            if(actualizado){
                usuario.setContrasenia(hash);
                sesion.setAttribute("usuario", usuario);
                response.sendRedirect("editarPerfil.jsp?errorpassok=1");
            }
            else{
                response.sendRedirect("editarPerfil.jsp?errorpass=1");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
    }

}
