package com.mycompany.java.translator;

import com.deepl.api.DeepLException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

public class TranslatorGUI extends JFrame {                              //New Class that inherites everything from the JFrame window this is what creates the GUI( A Blank Box)

    private final JTextArea inputTextArea;                               //Left side of the GUI/ this will allow the user to type and display text
    private final JTextArea outputTextArea;                             //Right side of the GUI/ this allows the user to see the translated text
    private final JComboBox<String> languageBox;                       //A Dropdown Menu that allows you to select the langauge you want to translate the text too.
    private final JButton openButton, translateButton, saveButton;    //The buttons that allow the Translator to work 
    private File selectedFile;                                       // This is the file that is selected it will change based on the user's selection         
    private String translatedText = "";                             //This is the context of the translated text

    public TranslatorGUI() {
        // Window setup
        setTitle("Java Translator");       
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              // Creates the X box on the top left
        setLocationRelativeTo(null);                                //Default location center
        setLayout(new BorderLayout(10, 10));                       // Top Panel for button

        // Create input and output text areas
        inputTextArea = new JTextArea();
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);

        outputTextArea = new JTextArea();                // This is the whole box of the VM 
        outputTextArea.setLineWrap(true);                // this is the line in the middle of the VM
        outputTextArea.setWrapStyleWord(true);           //
        outputTextArea.setEditable(false);               // user shouldn’t type here this is the right side 

        //  Allows you to split the window and allow for a left and right side 
        JSplitPane splitPane = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            new JScrollPane(inputTextArea),
            new JScrollPane(outputTextArea)
        );
        splitPane.setDividerLocation(340);
        add(splitPane, BorderLayout.CENTER);

        // Language dropdown
        String[] languages = {"DE - German", "ES - Spanish", "FR - French", "IT - Italian","JA - Japanese","RU - Russian","EL - Greek"};
        languageBox = new JComboBox<>(languages);

        //  Buttons
        openButton = new JButton("Open File");
        translateButton = new JButton("Translate");
        saveButton = new JButton("Save Translated File");

        //  Top panel
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Select Language:"));
        topPanel.add(languageBox);
        topPanel.add(openButton);
        topPanel.add(translateButton);
        topPanel.add(saveButton);

        add(topPanel, BorderLayout.NORTH);

        //  Button actions when the user clicks this it should perfomr the method action
        openButton.addActionListener(e -> openFile());
        translateButton.addActionListener(e -> translateText());
        saveButton.addActionListener(e -> saveFile());
    }

    //  Open and display file
    private void openFile() {
        selectedFile = FileHandler.getOpenFile();
        if (selectedFile != null) {
            String content = FileHandler.readFile(selectedFile.getAbsolutePath());
            inputTextArea.setText(content);
            outputTextArea.setText(""); // clear previous translation
        }
    }

    private void translateText() {
       String content = inputTextArea.getText().trim();

        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type or open a file first!");
            return;
        }

        try {
          String langCode = languageBox.getSelectedItem().toString().substring(0, 2).toLowerCase();
            translatedText = JavaTranslator.translateText(content, langCode);
            outputTextArea.setText(translatedText);
        } catch (DeepLException | InterruptedException ex) {
            JOptionPane.showMessageDialog(this, "Error during translation: " + ex.getMessage());
        }
   }

    //  Save the translated file
    private void saveFile() {
        if (translatedText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No translated text to save!");
            return;
        }

        try {
            File saveFile = FileHandler.getSaveFile();
            FileHandler.saveFile(translatedText, saveFile);
            JOptionPane.showMessageDialog(this, "File saved to: " + saveFile.getAbsolutePath());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TranslatorGUI().setVisible(true));
    
    }
}
