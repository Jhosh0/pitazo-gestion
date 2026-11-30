package controlador;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class Seguridad {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERACIONES = 65536;
    private static final int LONGITUD_BITS = 256;
    private static final int BYTES_SAL = 16;
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private Seguridad() {
    }

    public static String generarSal() {
        byte[] sal = new byte[BYTES_SAL];
        ALEATORIO.nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal);
    }

    public static String calcularHash(char[] contrasena, String sal) {
        PBEKeySpec spec = new PBEKeySpec(contrasena, Base64.getDecoder().decode(sal), ITERACIONES, LONGITUD_BITS);
        try {
            byte[] hash = SecretKeyFactory.getInstance(ALGORITMO).generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo calcular el hash de la contraseña.", e);
        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verificar(char[] contrasena, String sal, String hashGuardado) {
        byte[] calculado = Base64.getDecoder().decode(calcularHash(contrasena, sal));
        byte[] guardado = Base64.getDecoder().decode(hashGuardado);
        return MessageDigest.isEqual(calculado, guardado);
    }
}
