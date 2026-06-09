
package Configuracion;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Contrasenia {
    public static String hashPassword(String password) throws NoSuchAlgorithmException, InvalidKeySpecException{
        byte[] salt = new byte[16];
        
        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);
        
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536,256);
        
        //Selecciona el algoritmo
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        
        byte[] hash = skf.generateSecret(spec).getEncoded();
        
        return Base64.getEncoder().encodeToString(salt) + ";" + Base64.getEncoder().encodeToString(hash);
        
    }
   
    //Verificar contraseña
    public static boolean verificarPassword(String password, String hashAlmacenado) throws Exception{
        String[] partes = hashAlmacenado.split(";");
        byte[] salt = Base64.getDecoder().decode(partes[0]);
        byte[] hashOriginal = Base64.getDecoder().decode(partes[1]);
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 256);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hashNuevo = skf.generateSecret(spec).getEncoded();
        return MessageDigest.isEqual(hashOriginal, hashNuevo);
    }
}
