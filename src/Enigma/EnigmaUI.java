package Enigma;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EnigmaUI extends JFrame{

    private JButton resetButton;
    private JButton startButton;
    private JButton addMappingButton;
    private JComboBox<Integer>[] rotorIdComboBoxes;
    private JSpinner[] rotorPositionSpinners;
    private JPanel mappingPanel;
    private JScrollPane scrollPane;
    private EnigmaMain enigma;

    public EnigmaUI(EnigmaMain enigma) {
        this.enigma = enigma;
        openConfigurationWindow();
    }

    private void openConfigurationWindow(){
        setTitle("Enigma Configuration");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel rotorPanel = createRotorPanel();
        add(rotorPanel, BorderLayout.NORTH);

        JPanel plugboardPanel = createPlugboardPanel();
        add(plugboardPanel, BorderLayout.CENTER);

        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);


        setVisible(true);
    }

    private JPanel createPlugboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Plugboard Mappings"));

        mappingPanel = new JPanel();
        mappingPanel.setLayout(new BoxLayout(mappingPanel, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(mappingPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setPreferredSize(new Dimension(200, 200));
        panel.add(scrollPane, BorderLayout.CENTER);

        addMappingButton = new JButton("Add Mapping");
        addMappingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addMappingButton.addActionListener(e -> addMapping());
        panel.add(addMappingButton, BorderLayout.SOUTH);

        return panel;
    }

    private void addMapping() {
        JPanel mappingRow = new JPanel(new FlowLayout());
        JComboBox<Character> inputBox = new JComboBox<>(generateAlphabetArray());
        JComboBox<Character> outputBox = new JComboBox<>(generateAlphabetArray());
        JButton deleteButton = new JButton("X");

        deleteButton.addActionListener(e -> {
            mappingPanel.remove(mappingRow);
            mappingPanel.revalidate();
            mappingPanel.repaint();
        });

        mappingRow.add(inputBox);
        mappingRow.add(outputBox);
        mappingRow.add(deleteButton);
        mappingPanel.add(mappingRow);

        mappingPanel.revalidate();
        mappingPanel.repaint();
    }

    private Character[] generateAlphabetArray() {
        Character[] alphabet = new Character[26];
        for (int i = 0; i < 26; i++) {
            alphabet[i] = (char) ('A' + i);
        }
        return alphabet;
    }

    private JPanel createRotorPanel() {
        JPanel panel = new JPanel(new GridLayout(1, enigma.numOfRotors));
        panel.setBorder(BorderFactory.createLineBorder(Color.black, 2));

        rotorIdComboBoxes = new JComboBox[enigma.numOfRotors];
        rotorPositionSpinners = new JSpinner[enigma.numOfRotors];

        for (int i = enigma.numOfRotors - 1; i >= 0; i--) {
            JPanel rotorPanel = new JPanel(new BorderLayout());
            rotorPanel.setBorder(BorderFactory.createLineBorder(Color.black));

            JPanel idPanel = new JPanel(new FlowLayout());
            idPanel.add(new JLabel("Rotor " + (i + 1) + " ID:"));
            rotorIdComboBoxes[i] = new JComboBox<>(new Integer[]{1, 2, 3});
            rotorIdComboBoxes[i].setSelectedIndex(i);
            idPanel.add(rotorIdComboBoxes[i]);
            rotorPanel.add(idPanel, BorderLayout.NORTH);

            JPanel positionPanel = new JPanel(new FlowLayout());
            positionPanel.add(new JLabel("Initial Position:"));
            SpinnerModel spinnerModel = new SpinnerNumberModel(1, 1, enigma.numOfPositionsPerRotor, 1);
            rotorPositionSpinners[i] = new JSpinner(spinnerModel);
            positionPanel.add(rotorPositionSpinners[i]);
            rotorPanel.add(positionPanel, BorderLayout.CENTER);

            panel.add(rotorPanel);
        }

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> {
            for (int i = 0; i < enigma.numOfRotors; i++) {
                rotorIdComboBoxes[i].setSelectedIndex(i);
                rotorPositionSpinners[i].setValue(1);
            }
            mappingPanel.removeAll();
            mappingPanel.revalidate();
            mappingPanel.repaint();
        });
        panel.add(resetButton);

        startButton = new JButton("Start");
        startButton.addActionListener(e -> {
            int[] rotorIds = new int[enigma.numOfRotors];
            int[] rotorPositions = new int[enigma.numOfRotors];
            for (int i = 0; i < enigma.numOfRotors; i++) {
                rotorIds[i] = (int) rotorIdComboBoxes[i].getSelectedItem();
                rotorPositions[i] = (int) rotorPositionSpinners[i].getValue();
            }
            enigma.startUpUiMachine(rotorIds, rotorPositions, getPlugBoardMappings());
            dispose();
            openLetterInputWindow();
        });
        panel.add(startButton);


        return panel;
    }

    private void openLetterInputWindow() {
        JFrame letterInputFrame = new JFrame("Enigma Machine - Letter Input");
        letterInputFrame.setSize(400, 250); // Increased height to accommodate the new panel
        letterInputFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        letterInputFrame.setLayout(new BorderLayout());

        // Panel for displaying rotor positions
        JPanel rotorPositionPanel = new JPanel(new GridLayout(1, enigma.numOfRotors));
        rotorPositionPanel.setBorder(BorderFactory.createTitledBorder("Rotor Positions"));
        JLabel[] rotorPositionLabels = new JLabel[enigma.numOfRotors];

        for (int i = enigma.numOfRotors - 1; i >= 0; i--) { // Display rotors from 3 to 1
            JPanel singleRotorPanel = new JPanel(new BorderLayout());
            singleRotorPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

            JLabel rotorLabel = new JLabel("Rotor " + (i + 1), SwingConstants.CENTER);
            rotorPositionLabels[i] = new JLabel("1", SwingConstants.CENTER); // Default position
            rotorPositionLabels[i].setFont(new Font("Arial", Font.BOLD, 18));

            singleRotorPanel.add(rotorLabel, BorderLayout.NORTH);
            singleRotorPanel.add(rotorPositionLabels[i], BorderLayout.CENTER);

            rotorPositionPanel.add(singleRotorPanel);
        }

        // Panel for displaying the input and output letters
        JPanel letterPanel = new JPanel(new GridLayout(1, 2));

        // Input letter panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        JLabel inputLabel = new JLabel("Input Letter: ", SwingConstants.CENTER);
        JLabel inputLetterDisplay = new JLabel("", SwingConstants.CENTER);
        inputLetterDisplay.setFont(new Font("Arial", Font.BOLD, 35));
        inputPanel.add(inputLabel, BorderLayout.NORTH);
        inputPanel.add(inputLetterDisplay, BorderLayout.CENTER);
        inputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        // Output letter panel
        JPanel outputPanel = new JPanel(new BorderLayout());
        JLabel outputLabel = new JLabel("Encoded Letter: ", SwingConstants.CENTER);
        JLabel outputLetterDisplay = new JLabel("", SwingConstants.CENTER);
        outputLetterDisplay.setFont(new Font("Arial", Font.BOLD, 35));
        outputPanel.add(outputLabel, BorderLayout.NORTH);
        outputPanel.add(outputLetterDisplay, BorderLayout.CENTER);
        outputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        // Add panels to the letter panel
        letterPanel.add(inputPanel);
        letterPanel.add(outputPanel);

        // Add all panels to the frame
        letterInputFrame.add(rotorPositionPanel, BorderLayout.NORTH);
        letterInputFrame.add(letterPanel, BorderLayout.CENTER);

        // Add KeyListener to the frame
        letterInputFrame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                char inputChar = e.getKeyChar();
                if (Character.isLetter(inputChar)) {
                    // Display the input letter
                    inputLetterDisplay.setText(String.valueOf(inputChar).toUpperCase());

                    // Process the letter and display the encoded output
                    char encodedChar = enigma.processLetter(inputChar);
                    outputLetterDisplay.setText(String.valueOf(encodedChar));

                    // Update rotor positions
                    for (int i = 0; i < enigma.numOfRotors; i++) {
                        rotorPositionLabels[i].setText(String.valueOf(enigma.getRotorPosition(i)));
                    }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });

        // Ensure the frame can receive key events
        letterInputFrame.setFocusable(true);
        letterInputFrame.requestFocusInWindow();

        letterInputFrame.setVisible(true);
    }

    private ArrayList<Character[]> getPlugBoardMappings() {
        ArrayList<Character[]> mappings = new ArrayList<>();
        for (Component comp : mappingPanel.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel row = (JPanel) comp;
                JComboBox<Character> inputBox = (JComboBox<Character>) row.getComponent(0);
                JComboBox<Character> outputBox = (JComboBox<Character>) row.getComponent(1);
                mappings.add(new Character[]{(Character) inputBox.getSelectedItem(), (Character) outputBox.getSelectedItem()});
            }
        }
        return mappings;
    }
}
