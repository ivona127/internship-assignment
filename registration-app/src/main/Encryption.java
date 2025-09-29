package main;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Encryption {
    public static String encryption(String password) {
        String encoded = Base64.getEncoder().encodeToString(password.getBytes(StandardCharsets.UTF_8));
        return encoded;
    }

    public static String decryption(String password) {
        String decoded = new String(Base64.getDecoder().decode(password), StandardCharsets.UTF_8);
        return decoded;
    }
}
