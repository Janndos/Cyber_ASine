package core;
import model.EncryptedData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;


public class Encryptor {
    public EncryptedData encrypt(String text, byte[] key) {
        System.out.println("PLAIN TEXT: " + text);
        System.out.print("ENCRYPTION KEY (hex): ");
        for (byte b : key) System.out.printf("%02X ", b);
        System.out.println("\n");

        List<Double> encrypted = new ArrayList<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            double x = charToFloat(c);
            System.out.println("Encrypting '" + c + "' -> float: " + x);

            double[] keyParts = KeyGenerator.generateKeyParts(key, i);
            System.out.println("Key parts: " + Arrays.toString(keyParts));

            for (int j = 0; j < keyParts.length; j++) {
                x = Math.sin(x + keyParts[j]);
                System.out.printf("After round %d: %.6f%n", j + 1, x);
            }

            encrypted.add(x);
            System.out.printf("Final encrypted value for '%c': %.6f%n\n", c, x);
        }

        Collections.shuffle(encrypted, new Random(Arrays.hashCode(key)));
        return new EncryptedData(encrypted, text.length());
    }

    private double charToFloat(char c) {
        return ((int) c - 128) / 128.0;
    }
}
