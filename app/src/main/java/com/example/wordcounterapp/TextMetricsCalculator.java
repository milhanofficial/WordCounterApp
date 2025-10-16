// Created by Md Milhan
package com.example.wordcounterapp;

public class TextMetricsCalculator {

    // Count sentences using regex
    public int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        // Regex to split sentences by . ! ? followed by space or end of string
        String[] sentences = text.split("[.!?]+\\s+");
        // Filter out empty strings
        int count = 0;
        for (String sentence : sentences) {
            if (!sentence.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    // Count words using regex
    public int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        // Regex: split by spaces, commas, or dots
        String[] words = text.split("[\\s,.]+");
        // Filter out empty strings
        int count = 0;
        for (String word : words) {
            if (!word.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    // Count characters without regex
    public int countCharacters(String text) {
        if (text == null) {
            return 0;
        }
        return text.length();
    }

    // Count numbers without regex
    public int countNumbers(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        int numberCount = 0;
        boolean inNumber = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isDigit(c)) {
                if (!inNumber) {
                    numberCount++;
                    inNumber = true;
                }
            } else {
                inNumber = false;
            }
        }
        return numberCount;
    }
}