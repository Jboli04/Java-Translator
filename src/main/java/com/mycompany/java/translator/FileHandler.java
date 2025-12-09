package com.mycompany.java.translator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import java.util.Scanner;

public class FileHandler {
    
    // Global variable to store file content
    private static String fileContent = "";
    
    public static File getOpenFile() {
        JFileChooser chooser = new JFileChooser();                    // This will make an object of JFileChooser so the GUI can come to life
        chooser.setCurrentDirectory(new File("."));                  // This will set the directory to a default location meaning I can pick a file from any folder in my computer 
        chooser.setDialogTitle("Select a File to read  ");          // This is the title at the top of the page 

        int result = chooser.showOpenDialog(null);                  // This will assign the option that the user has choosen in a result variable
        if (result == javax.swing.JFileChooser.APPROVE_OPTION) {    // if the user selects a file if he doesn't this would not return anything 
            return chooser.getSelectedFile();
        } 
        else {
            System.out.println("************************************************************");
            System.out.println("                     File not selected                      ");
            System.out.println("************************************************************\n");
            return getOpenFile(); 
        }       
    }
     // Method to read the content of the file
    public static String readFile(String fileName) {
        try {
            File file = new File(fileName);                         // Creates a File object of the file you choose to read
            Scanner scanner = new Scanner(file);                    // This will allow you to read the context of that file
            while (scanner.hasNextLine()) {                         // makes sure the next line isn't blank has to be a while loop because you want it to keep looping
                fileContent += scanner.nextLine() + "\n"; // concatenate into each line
            }
            scanner.close();
        } catch (IOException e) {
            System.out.println("Error reading file. Make sure to select a text file(txt).");
        }
        return fileContent;
    }
    public static void saveFile(String text, File file) throws IOException {
        FileWriter writer = new FileWriter(file);            // opens the target file for writing.
        writer.write(text);                                 // Writes the context into Selected file path/name
        writer.close();                                    // Closes and saves the changes of the context
    }
    
    public static File getSaveFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("."));
        chooser.setDialogTitle("Select location to save translated file ");

        int result = chooser.showSaveDialog(null);
        if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        } else {
            System.out.println("************************************************************");
            System.out.println("              Save Location. Not Selected                   ");
            System.out.println("************************************************************\n");
            return getSaveFile(); 
        }
    }  
}
