package engine;
import java.util.HashSet;

import java.util.Set;

public class Word {
    public static Set<String> stopWords = new HashSet<>();
           private String prefix;
           private String text;
           private String suffix;

           // Constructor for Word class
          private Word( String prefix, String text,String suffix){
               this.prefix = prefix;
              this.text= text;
               this.suffix = suffix;
           }


    // Check if the word is a keyword
           public boolean isKeyword() {
                String regex = "^[a-zA-Z]+([-'][a-zA-Z]+)*$";
                String lowerCaseText = text.toLowerCase();
                return !stopWords.contains(lowerCaseText) && !text.isEmpty() && text.matches(regex);
            }
    public String getText() {
        return text;
    }

    public String getPrefix() {
        return prefix;
    }

    public String getSuffix() {
        return suffix;
    }
   // Override equals method for case-insensitive comparison
    @Override
    public boolean equals(Object o) {
          if(this == o) {
              return true;
          }
          if(o == null || getClass() != o.getClass()) {
                   return false;
          }
        Word other = (Word) o;
        return this.getText().equalsIgnoreCase(other.getText());
    }

    @Override
    public String toString() {
        return  prefix + text + suffix;
    }


    public static Word createWord(String rawText) {
        if (rawText == null || rawText.isEmpty()) {
            return new Word("", "", "");// Invalid word
        }
        String prefix = "";
        String text = "";
        String suffix = "";

        int i = 0;
        while (i < rawText.length() && !Character.isLetter(rawText.charAt(i))) {
            prefix += rawText.charAt(i); // Get prefix first
            i++;
        }

        while (i < rawText.length() && (Character.isLetter(rawText.charAt(i)) || rawText.charAt(i) == '\'' || rawText.charAt(i) == '-')) {
            text += rawText.charAt(i); // Get main text part
            i++;
        }

        while (i < rawText.length()) {
           suffix += rawText.charAt(i); // Get suffix last
            i++;
        }

        // Check if the text part is valid
        if (text.matches(".*\\d.*") || text.isEmpty() || !text.matches("^[a-zA-Z]+([-'][a-zA-Z]+)*$")) {
            return new Word("", "", ""); // Invalid word if it contains numbers or is empty
        }

        // Check for suffix
        if (text.endsWith("'s") || text.endsWith("'d")) {
            suffix = text.substring(text.length() - 2);
            text = text.substring(0, text.length() - 2);
        } else if (rawText.endsWith("'")) {
            suffix = "'";
            text = rawText.substring(0, rawText.length() - 1);
        }

        return new Word(prefix, text, suffix);
    }

    public static boolean loadStopWords(String fileName) {
        try (java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(java.nio.file.Paths.get(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stopWords.add(line.trim().toLowerCase());
            }
            return true;
        } catch (java.io.IOException e) {
            return false;
        }
    }
    }



