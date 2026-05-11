import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        File file = new File("TestExercice3.txt");
        int totalWords = 0;

        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] words = line.split("\\s+");
                    totalWords += words.length;
                }
            }
            scanner.close();
            System.out.println("Total : " + totalWords + " mots.");
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé.");
        }
    }
}
