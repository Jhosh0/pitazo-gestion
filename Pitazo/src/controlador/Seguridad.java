/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 *
 * @author jhosh0
 */
public class Seguridad {
    private static final int ITERACIONES = 65536;
    private static final int BITS_HASH = 256;

    private Seguridad() { }

    //sal aleatoria base64
    public static String generarSal() {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal);
    }

    // Calcula el hash de la contraseña con la sal dada.
    public static String calcularHash(String clave, String salBase64) {
        try {
            PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(),
                    Base64.getDecoder().decode(salBase64), ITERACIONES, BITS_HASH);
            SecretKeyFactory fabrica = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return Base64.getEncoder().encodeToString(fabrica.generateSecret(spec).getEncoded());
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException("No se pudo calcular el hash de la contraseña.", e);
        }
    }

    // Compara la contraseña escrita con el hash guardado.
    public static boolean coincide(String clave, String sal, String hashGuardado) {
        return MessageDigest.isEqual(
                calcularHash(clave, sal).getBytes(StandardCharsets.UTF_8),
                hashGuardado.getBytes(StandardCharsets.UTF_8));
    }
}
