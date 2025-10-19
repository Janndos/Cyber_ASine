import java.util.ArrayList;

public interface FullTextProcessingAlgorithm {
    String encrypt(String input);
    String decrypt(String input);
    ArrayList<String> steps = new ArrayList<>();
}
