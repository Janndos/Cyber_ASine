package model;

import java.util.List;

public class EncryptedData {
    private final List<Double> encryptedValues;
    private final int originalLength;

    public EncryptedData(List<Double> values, int length) {
        this.encryptedValues = values;
        this.originalLength = length;
    }

    public List<Double> getEncryptedValues() {
        return encryptedValues;
    }

    public int getOriginalLength() {
        return originalLength;
    }
}
