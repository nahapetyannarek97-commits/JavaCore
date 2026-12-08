package homeworks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        return Files.readString(Path.of(path));
    }

    public int countWords(String path) throws IOException {
        String text = readFile(path);
        if (text.trim().isEmpty()) {
            return 0;
        }

        text = text.replace(".", "")
                .replace(",", "")
                .replace("!", "")
                .replace("?", "")
                .replace(";", "")
                .replace(":", "");

        String[] words = text.split("\\s+");
        return words.length;

    }

    public int countCharacters(String path) throws IOException {
        String text = readFile(path);
        return text.length();
    }

    public int countLines(String path) throws IOException {
        String text = readFile(path);
        if (text.isEmpty()) {
            return 0;
        }
        String[] lines = text.split("\\R");
        return lines.length;
    }

    public int countWordOccurrences(String path, String word) throws IOException {

        String text = readFile(path);

        text = text.replace(".", "").replace(",", "").replace("!", "").replace("?", "");

        String[] words = text.split("\\s+");

        int cont = 0;

        for (int i = 0; i < words.length; i++) {
            if (words[i].equalsIgnoreCase(word)) {
                cont++;
            }
        }
        return cont;
    }

    public String findLongestWord(String path) throws IOException {

        String text = readFile(path);

        text = text.replace(".", "").replace(",", "").replace("!", "").replace("?", "");

        String[] words = text.split("\\s+");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }
        return longestWord;
    }

    public int countCharacter(String path, char c) throws IOException {

        String text = readFile(path);

        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String text = readFile(path);

        String[] lines = text.split("\\R");

        String longestLine = "";

        for (int i = 0; i < lines.length; i++) {
            if (lines[i].length() > longestLine.length()) {
                longestLine = lines[i];
            }
        }
        return longestLine;
    }


    // Bonus 1

    public int countSentences(String path) throws IOException {
        String text = readFile(path);
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.' || c == '!' || c == '?') {
                count++;
            }
        }
        return count;
    }

    // bonus 3

    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        String report = "File analysis report\n"
                + "Total Words: " + countWords(path) + "\n"
                + "Total characters: " + countCharacter(path, 'c') + "\n"
                + "Total lines: " + countLines(path) + "\n"
                + "Total sentences: " + countSentences(path) + "\n"
                + "Longest word: " + findLongestWord(path) + "\n"
                + "Longest line: " + findLongestLine(path) + "\n";

        Files.writeString(Path.of(outputPath), report);
    }

}


