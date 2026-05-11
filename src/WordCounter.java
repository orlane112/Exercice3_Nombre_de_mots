import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Analyseur de fichiers texte
 * Cette classe permet d'automatiser le comptage de mots dans un document source.
 */
public class WordCounter {
    public static void main(String[] args) {
        // Chargement du fichier via un objet File
        File file = new File("TestExercice3.txt");
        int totalWords = 0;

        // Gestion de l'exception si le fichier est manquant (Sécurité du programme)
        try {
            Scanner scanner = new Scanner(file);

            // Lecture séquentielle ligne par ligne pour optimiser la mémoire
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                // On vérifie que la ligne contient du texte avant de compter
                if (!line.isEmpty()) {
                    // split("\\s+") sépare les mots même s'il y a plusieurs espaces
                    String[] words = line.split("\\s+");
                    totalWords += words.length;
                }
            }

            // Libération des ressources et affichage du compteur
            scanner.close();
            System.out.println("Analyse terminée avec succès.");
            System.out.println("Nombre total de mots détectés : " + totalWords);

        } catch (FileNotFoundException e) {
            // Retour utilisateur en cas d'erreur de chemin de fichier
            System.out.println("Erreur critique : Impossible de localiser 'TestExercice3.txt'.");
        }
    }
}
