
package ModeloDao;

import Configuracion.Conexion;
import Modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    public void Insertar(Usuario u){
        String sql = "INSERT INTO usuario(nombre, apellido, correo, contrasenia) VALUES(?,?,?,?)";

        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getCorreo());
            ps.setString(1, u.getContrasenia());
            
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public List<Usuario> listar(){
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        
        try(Connection con = Conexion.conexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            
            while(rs.next()){
                Usuario u = new Usuario();
                u.setId(rs.getInt("id_usuarios"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setCorreo(rs.getString("Correo"));
                u.setContrasenia(rs.getString("contrasenia"));
                lista.add(u);
            }          
        } catch(Exception e){
            e.printStackTrace();
        }
        return lista;
    }
    
    public Usuario obtenerPorId(int id){
        Usuario u = null;
        String sql = "SELECT * FROM usuario WHERE id_usuarios=?";
        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                u = new Usuario();
                u.setId(rs.getInt("id_usuarios"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setCorreo(rs.getString("Correo"));
                u.setContrasenia(rs.getString("contrasenia"));
            }
            
        } catch(Exception e){
            e.printStackTrace();
        }
        return u;
    }
    
    public void actualizar(Usuario u){
        String sql = "UPDATE usuario SET nombre=?, apellido=?, correo=?, contrasenia=? WHERE id_usuarios=?";
        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getContrasenia());
            ps.setInt(5, u.getId());
        } catch(Exception e){
            e.printStackTrace();
        }
        
    }
    
    public void eliminar(int id){
        String sql = "DELATE FROM usuario WHERE id_usuarios=?";
        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e){
            e.printStackTrace();
        }
        
        
    }

    public Usuario ValidarUsuario(String usuario, String password){
       Usuario u = null;
       try{
           Connection cn = Conexion.conexion();
           String sql = "SELECT * FROM usuario WHERE correo=?";
           PreparedStatement ps = cn.prepareStatement(sql);
           
           ps.setString(1, usuario);
           ResultSet rs = ps.executeQuery();
           if (rs.next()){
               String hash = rs.getString("contrasenia");
               boolean correcto = Configuracion.Contrasenia.verificarPassword(password, hash);
               if (correcto){
                   u = new Usuario();
                   u.setId(rs.getInt("id_usuarios"));
                   u.setCorreo(rs.getString("correo"));
                   u.setNombre(rs.getString("nombre"));
               }
           }    
       }
       catch (Exception e){
           e.printStackTrace();
       }
       return u;
    }

    public boolean registrar(Usuario u) {
        try{
            Connection con = Conexion.conexion(); 
            String sql = "INSERT INTO usuario(nombre, apellido, correo, contrasenia) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getContrasenia());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
        }        
        return false;
    }

    public boolean actualizarPassword(int id, String passwordHash) {
   
        try {
            Connection con = Conexion.conexion();
            String sql = "UPDATE usuario SET contrasenia=? WHERE id_usuarios=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, passwordHash);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}

