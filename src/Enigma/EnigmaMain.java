package Enigma;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EnigmaMain {

    public final int numOfRotors = 3; //Including the final, stationary rotor
    public final int numOfPositionsPerRotor = 26;

    private ArrayList<Rotor> rotors = new ArrayList<>();


    private PlugBoard plugBoard = new PlugBoard();


    public char processLetter(char initLetter){

        if(rotors == null){
            System.out.println("Error! Machine configuration not established!");
        }

        turnRotors();

        char letterAtPlugBoard = plugBoard.getOutput(initLetter);

        int position = letterToInitialPosition(letterAtPlugBoard);

        //Forward pass, including stationary rotor at the end
        for(int i = 0; i < numOfRotors + 1; i++){
            Rotor currentRotor = rotors.get(i);
            position = currentRotor.encodeRightToLeft(position);
        }

        //Backwards pass, without rotations and without the final
        for(int i = numOfRotors - 1; i >= 0; i--){
            Rotor currentRotor = rotors.get(i);
            position = currentRotor.encodeLeftToRight(position);
        }

        letterAtPlugBoard =  plugBoard.getOutput(finalPositionToLetter(position));

        return letterAtPlugBoard;

    }

    private void turnRotors() {

        boolean willTurnNextRotor = true; //First rotor always rotates

        for(int i = 0; i < numOfRotors; i++){
            Rotor currentRotor = rotors.get(i);
            if(willTurnNextRotor){
                currentRotor.rotate();
                //System.out.println("Rotor " + i + " rotated");
                willTurnNextRotor = currentRotor.willTurnNextRotor();
            }
        }
    }

    private int letterToInitialPosition(char letter) {
        letter = Character.toUpperCase(letter);
        if (letter >= 'A' && letter <= 'Z') {
            return letter - 'A' + 1;
        }
        throw new IllegalArgumentException("Invalid letter: " + letter);
    }

    private char finalPositionToLetter(int position) {
        if (position >= 1 && position <= 26) {
            return (char) ('A' + position - 1);
        }
        throw new IllegalArgumentException("Invalid number: " + position);
    }

    /**
     Initializes the rotors' parameters (ID and position of each).
     Later, this will also initialize the plug-board's configuration.
     */
    public void startUpTerminalMachine(){

        int[] rotorIds = new int[numOfRotors];
        int[] rotorInitPositions = new int[numOfRotors];

        for (int i = 1; i <= numOfRotors; i++){
            Scanner scanner = new Scanner(System.in);

            while(true) {
                try {
                    System.out.print("Enter the ID of rotor " + i + " (1-3): ");
                    int id = Integer.parseInt(scanner.next());
                    if (id < 1 || id > numOfRotors){
                        throw new Exception();
                    }
                    rotorIds[i - 1] = id;
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid ID. Try again.");
                }
            }

            while(true) {
                try {
                    System.out.print("Enter the initial position of rotor " + i + " (1-26): ");
                    int position = Integer.parseInt(scanner.next());
                    if (position < 1 || position > numOfPositionsPerRotor){
                        throw new Exception();
                    }
                    rotorInitPositions[i - 1] = position;
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid ID. Try again.");
                }
            }

        }

        for(int i = 0; i < numOfRotors; i++){
            rotors.add(new Rotor(rotorInitPositions[i], rotorIds[i]));
        }

        //Add stationary final rotor
        rotors.add(new Rotor(1, 4));

    }

    public void startUpUiMachine(int[] rotorIds, int[] rotorInitPositions, ArrayList<Character[]> plugBoardMappings){

        for(int i = 0; i < numOfRotors; i++){
            rotors.add(new Rotor(rotorInitPositions[i], rotorIds[i]));
        }

        for(Character[] pair : plugBoardMappings){
            plugBoard.plug(pair[0], pair[1]);
        }

        //Add stationary final rotor
        rotors.add(new Rotor(1, 4));


    }

    public void perLetterInput(){

        while(true) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter letter: ");
            char letter = scanner.next().charAt(0);

            if(!Character.isLetter(letter)){
                System.out.println("Invalid input.");
                continue;
            }

            letter = processLetter(letter);
            System.out.println(letter);
        }
    }

    public int getRotorPosition(int rotorIndex){
        try{
           assert rotorIndex >= 0 && rotorIndex < numOfRotors;
        }
        catch (Exception e){
            System.out.println("Invalid rotor index.");
        }

        return rotors.get(rotorIndex).getPositionAtX();

    }






}
