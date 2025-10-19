package core;

import java.security.SecureRandom;

public class KeyProducer {
    private static final int DEFAULT_KEY_LENGTH = 32;

    public static byte[] generateRandomKey() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] key = new byte[DEFAULT_KEY_LENGTH];
        secureRandom.nextBytes(key); 
        return key;
    }
}
