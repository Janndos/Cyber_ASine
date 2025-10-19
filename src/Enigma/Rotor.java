package Enigma;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class Rotor {

    private int positionAtX;
    private final int rotorId;

    private boolean willNextRotorRotate = false;

    private static final String rotorsCsvPath = "resources/enigma.csv";

    private final Map<Integer, Integer> mappingsRtoL = new HashMap<>(); //Right position, Left position
    private final Map<Integer, Integer> mappingsLtoR = new HashMap<>(); //Left position, Right position

    public Rotor(int initPositionAtX, int rotorId) {
        assert(initPositionAtX >= 1 && initPositionAtX <= 26);
        assert(rotorId >= 1 && rotorId <= 4);
        positionAtX = initPositionAtX;
        this.rotorId = rotorId;
        buildMappingsFromCsv();

    }

    //method below adapted from chatgpt
    private void buildMappingsFromCsv(){

        try (BufferedReader br = new BufferedReader(new FileReader(rotorsCsvPath))) {
            String line = br.readLine(); // Skip header (column titles)

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int fileRotorId = Integer.parseInt(parts[0]);

                if (fileRotorId == this.rotorId) {
                    for (int i = 1; i <= 26; i++) {
                        mappingsRtoL.put(i, Integer.parseInt(parts[i]));
                        mappingsLtoR.put(Integer.parseInt(parts[i]), i);
                    }
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
    //method above adapted from chatgpt

    public void rotate(){



        if(positionAtX < 26){
            willNextRotorRotate = false;
            positionAtX++;
        }
        else{
            willNextRotorRotate = true;
            positionAtX = 1;
        }

    }

    public int encodeRightToLeft(int inputPosition){
        int positionWithRotation = (inputPosition + positionAtX - 1) % 26;
        if(positionWithRotation == 0){
            positionWithRotation = 26;
        }
        int rawOutput = mappingsRtoL.get(positionWithRotation);

        return (((rawOutput - positionAtX + 1) % 26) + 26) % 26 + 1;
    }

    public int encodeLeftToRight(int inputPosition){
        int positionWithRotation = (inputPosition + positionAtX - 1) % 26;
        if(positionWithRotation == 0){
            positionWithRotation = 26;
        }
        int rawOutput = mappingsLtoR.get(positionWithRotation);

        return (((rawOutput - positionAtX + 1) % 26) + 26) % 26 + 1;
    }

    public boolean willTurnNextRotor(){
        return willNextRotorRotate;
    }

    public int getPositionAtX() {
        return positionAtX;
    }
}
