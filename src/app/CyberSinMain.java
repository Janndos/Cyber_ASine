package app;

import core.Encryptor;
import core.Decryptor;
import model.EncryptedData;
import core.KeyProducer;

public class CyberSinMain {
    public static void main(String[] args) {
        String input = "Hello World!";
        byte[] key = KeyProducer.generateRandomKey();

        Encryptor encryptor = new Encryptor(); // Fixed capitalization
        Decryptor decryptor = new Decryptor(); // Fixed capitalization

        EncryptedData encrypted = encryptor.encrypt(input, key);
        System.out.println("Encrypted: " + encrypted.getEncryptedValues());

        String decrypted = decryptor.decrypt(encrypted, key);
        System.out.println("Decrypted: " + decrypted);
    }
}
