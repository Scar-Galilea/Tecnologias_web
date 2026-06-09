package ModeloDao;

import java.sql.*;
import Configuracion.Conexion;
import Modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    
    public void Insertar(Usuario u){
        String sql = "INSERT INTO usuario(nombre, email) VALUES(?,?)";

        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, u.getNombre());
            ps.setString(1, u.getEmail());   
            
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
                u.setEmail(rs.getString("email"));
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
                u.setEmail(rs.getString("email"));  
            }
            
        } catch(Exception e){
            e.printStackTrace();
        }
        return u;
    }
    
    public void actualizar(Usuario u){
        String sql = "UPDATE usuario SET nombre=?, email=? WHERE id_usuarios=?";
        try (Connection con = Conexion.conexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getId());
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
    
    
    
}
