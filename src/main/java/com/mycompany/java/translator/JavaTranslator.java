package com.mycompany.java.translator;

import com.deepl.api.DeepLClient;
import com.deepl.api.TextResult;
import com.deepl.api.DeepLException;

public class JavaTranslator {

    // Method to translate fileContent using DeepL API
    public static String translateText(String text, String targetLang) throws DeepLException, InterruptedException {
        String authKey = "3df9aa89-f3f9-4d17-a841-b3a6bd9dfa51:fx"; // API Key

        if (authKey == null) {
            System.out.println("Error: DeepL API key not set.");
            return "";
        }
        DeepLClient client = new DeepLClient(authKey);

        // Translate fileContent to the language that the user chooses.
        TextResult result = client.translateText(text, null, targetLang);

        // Store the translated text into results 
        return result.getText();
    }   
}
