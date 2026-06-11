package Util;

import org.mindrot.jbcrypt.BCrypt;

public class Encriptador {

    // Encriptar contraseña
    public static String encriptar(
            String password
    ) {

        return BCrypt.hashpw(
                password,
                BCrypt.gensalt()
        );
    }

    // Verificar contraseña
    public static boolean verificar(
            String password,
            String passwordHash
    ) {

        return BCrypt.checkpw(
                password,
                passwordHash
        );
    }
}
