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

        System.out.println("Total Characters: " + analyzer.countCharacters(path));

        System.out.println("Total Lines: " + analyzer.countLines(path));

        System.out.println("Java occurrences: " + analyzer.countWordOccurrences(path, "Java"));

        System.out.println("The longest word: " + analyzer.findLongestWord(path));

        System.out.println("Characters count: " + analyzer.countCharacter(path, 'c'));

        System.out.println("The longest line: " + analyzer.findLongestLine(path));

        System.out.println("Total sentences: " + analyzer.countSentences(path));

        analyzer.writeAnalysisToFile(path, "analysis txt");
        System.out.println("analysis saved!");
    }
}
