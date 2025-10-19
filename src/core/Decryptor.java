
package core;

import model.EncryptedData;
import java.util.ArrayList; 
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Decryptor {
    public String decrypt(EncryptedData data, byte[] key) {
        List<Double> shuffled = data.getEncryptedValues();
        int length = data.getOriginalLength();

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < length; i++) indices.add(i);
        Collections.shuffle(indices, new Random(Arrays.hashCode(key)));

        Double[] ordered = new Double[length];
        for (int i = 0; i < length; i++) {
            ordered[indices.get(i)] = shuffled.get(i);
        }

        System.out.println("\nDECRYPTION PROCESS:");

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ordered.length; i++) {
            double y = ordered[i];
            System.out.printf("Decrypting float %.6f at position %d%n", y, i);

            double[] keyParts = KeyGenerator.generateKeyParts(key, i);
            System.out.println("Key parts: " + Arrays.toString(keyParts));

            for (int j = keyParts.length - 1; j >= 0; j--) {
                y = Math.asin(y) - keyParts[j];
                System.out.printf("After inverse round %d: %.6f%n", keyParts.length - j, y);
            }

            char c = floatToChar(y);
            System.out.printf("Recovered character: '%c'%n\n", c);
            sb.append(c);
        }

        return sb.toString();
    }

    private char floatToChar(double x) {
        int val = (int) Math.round(x * 128 + 128);
        return (char) Math.max(0, Math.min(255, val));
    }
}
