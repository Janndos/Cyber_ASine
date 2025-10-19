package core;

import java.util.Random;
public class KeyGenerator {
    public static double[] generateKeyParts(byte[] key, int position) {
        long derivedSeed = 0;
        for (int i = 0; i < key.length; i++) {
            derivedSeed += ((long) key[i] & 0xFF) << (8 * (i % 8));
        }
        derivedSeed ^= (long) position * 7919; // introduce position-specific variance

        Random rng = new Random(derivedSeed);
        double[] parts = new double[5];
        for (int i = 0; i < 5; i++) {
            parts[i] = -0.5 + rng.nextDouble(); // range [-0.5, 0.5]
        }
        return parts;
    }
}
