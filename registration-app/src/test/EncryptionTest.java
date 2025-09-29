package test;

import main.Encryption;
import org.junit.Test;
import static org.junit.Assert.*;

public class EncryptionTest {

    @Test
    public void testEncryptionAndDecryption() {
        String password = "my@Password123";

        String encrypted = Encryption.encryption(password);
        String decrypted = Encryption.decryption(encrypted);

        assertNotNull(encrypted);
        assertNotEquals(password, encrypted);
        assertEquals(password, decrypted);
    }
}
