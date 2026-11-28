Java Translator

Type it. Drop in a file. Get it back in another language.

Stack: Java · Swing · DeepL REST API · JSON · File I/O · UML

Overview:

Java Translator is a desktop app that connects to the DeepL REST API to translate text two ways:
Interactive mode: type text into the app and get a translation instantly
Bulk mode: point it at an external document and get a fully translated output file back
Features
Swing desktop interface
Live text translation through DeepL
Document translation: reads a file, translates the content, and writes a new output file
REST integration: builds contextual API requests and parses the JSON responses
Reusable translation workflow: one pipeline serves both modes

How It Works

 Input (typed text  OR  external file)
              │
              ▼
              
   Retrieve content (File I/O)
              │
              ▼
              
   Build contextual API request
              │
              ▼
              
 DeepL REST API  ──►  JSON response
              │
              ▼
              
   Parse JSON → translated text
              │
              ▼
              
   Display in UI  /  Write output file
   
Design:

I architected the app around a single, reusable workflow rather than separate code paths for each mode, and used UML to plan the structure before implementing it. That planning made it much easier to keep the interface, the API layer, and the file handling cleanly separated.
Getting Started
Get a DeepL API key at deepl.com/pro-api.
Clone the repo:
bash
git clone https://github.com/<your-username>/java-translator.git
Add your API key where the project expects it (for example, a config file or environment variable).

Compile and run:
bash
javac Main.java
java Main


What I Learned
Consuming a third-party REST API from Java
Parsing and working with JSON responses
Building a desktop UI with Swing
Turning a UML design into working code
Author

Jonathan Bolivar · Web Programmer & Software Engineer
