package homeworks;

import java.io.IOException;

public class FileAnalyzerMain {
    public static void main(String[] args) throws IOException {

        FileAnalyzer analyzer = new FileAnalyzer();
        String path = "simple.txt";
        try {
            System.out.println("File content: ");
            System.out.println(analyzer.readFile(path));
            System.out.println();
            System.out.println("Total Words: " + analyzer.countWords(path));
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        try {
            System.out.println("Total Characters: " + analyzer.countCharacters(path));
        } catch (IOException e) {
            System.out.println("Error  counting characters: " + e.getMessage());
        }

        try {
            System.out.println("Total Lines: " + analyzer.countLines(path));
        } catch (IOException e) {
            System.out.println("Error counting lines: " + e.getMessage());
        }

        try {
            System.out.println("Java occurrences: " + analyzer.countWordOccurrences(path, "Java"));

        } catch (IOException e){
            System.out.println("Error counting word occurrences: " + e.getMessage());
        }

        try {
            System.out.println("The longest word: " + analyzer.findLongestWord(path));
        } catch (IOException e){
            System.out.println("Error finding longest word:  " + e.getMessage());
        }

        try {
            System.out.println("Characters count: " + analyzer.countCharacter(path, 'c'));
        } catch (IOException e) {
            System.out.println("Error counting characters 'c': " + e.getMessage());
        }

        try {
            System.out.println("The longest line: " + analyzer.findLongestLine(path));
        } catch (IOException e) {
            System.out.println("Error finding longest line: " + e.getMessage());
        }

        try {
            System.out.println("Total sentences: " + analyzer.countSentences(path));
        } catch (IOException e) {
            System.out.println("Error counting sentences: " + e.getMessage());
        }

        try {
            analyzer.writeAnalysisToFile(path, "analysis txt");
            System.out.println("analysis saved!");
        } catch (IOException e) {
            System.out.println("Error writing analysis to file: " + e.getMessage());
        }

    }
}
