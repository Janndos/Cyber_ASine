package Enigma;

import java.util.HashMap;
import java.util.Map;

public class PlugBoard {

    private Map<Character, Character> plugBoard;

    public PlugBoard() {
        initializeBoard();
    }

    private void initializeBoard(){
        plugBoard = new HashMap<>();
        for(char c = 'A'; c <= 'Z'; c++){
            plugBoard.put(c, c);
        }
    }

    public void plug(Character c1, Character c2){
        c1 = Character.toUpperCase(c1);
        c2 = Character.toUpperCase(c2);

        if(plugBoard.get(c1).equals(c2)){
            plugBoard.replace(c1, c2);
            plugBoard.replace(c2, c1);
        }
        else {
            Character firstEnd = plugBoard.get(c1);
            Character secondEnd = plugBoard.get(c2);

            plugBoard.replace(firstEnd, firstEnd);
            plugBoard.replace(secondEnd, secondEnd);
            plugBoard.replace(c1, c2);
            plugBoard.replace(c2, c1);
        }
    }

    public Character getOutput(Character input){
        input = Character.toUpperCase(input);
        return plugBoard.get(input);
    }




}
