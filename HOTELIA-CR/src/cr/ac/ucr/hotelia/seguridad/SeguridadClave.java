// HOTELIA - SeguridadClave.java
// Genera y verifica contraseñas protegidas con PBKDF2 y sal aleatoria.
 
package cr.ac.ucr.hotelia.seguridad;
import java.security.*;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.*;
public final class SeguridadClave {
    private static final int ITERACIONES=600000, LONGITUD=256;
    private SeguridadClave() {
    }
    // Método generarHash: realiza una responsabilidad de esta clase.
    public static String generarHash(String clave) {
        byte[] sal=new byte[16];
        new SecureRandom().nextBytes(sal);
        byte[] hash=derivar(clave.toCharArray(),sal,ITERACIONES);
        return ITERACIONES+":"+Base64.getEncoder().encodeToString(sal)+":"+Base64.getEncoder().encodeToString(hash);
    }
    // Método verificar: realiza una responsabilidad de esta clase.
    public static boolean verificar(String clave,String almacenado) {
        try {
            String[] p=almacenado.split(":");
            if(p.length!=3)return false;
            int iter=Integer.parseInt(p[0]);
            if(iter<10000||iter>1000000)return false;
            byte[] sal=Base64.getDecoder().decode(p[1]);
            byte[] esperado=Base64.getDecoder().decode(p[2]);
            return MessageDigest.isEqual(esperado,derivar(clave.toCharArray(),sal,iter));
        }
        catch(RuntimeException e) {
            return false;
        }
    }
    // Método derivar: realiza una responsabilidad de esta clase.
    private static byte[] derivar(char[] clave,byte[] sal,int iter) {
        PBEKeySpec spec=new PBEKeySpec(clave,sal,iter,LONGITUD);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        }
        catch(GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo derivar la clave",e);
        }
        finally {
            spec.clearPassword();
            Arrays.fill(clave,'\0');
        }
    }
}
