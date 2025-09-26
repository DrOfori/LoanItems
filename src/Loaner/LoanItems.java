package Loaner;
import java.util.Scanner;

public class LoanItems {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Hilsen
            System.out.println("Velkommen til La Biblioteca!");

            // Spørg hvor mange enheder
            int antal = 0;
            while (antal <= 0) {
                System.out.print("Hvor mange låneenheder vil du indtaste? ");

                // tjekker om der er et heltal
                if (scanner.hasNextInt()) {
                    antal = scanner.nextInt();
                    scanner.nextLine();
                    if (antal <= 0) {
                        System.out.println("Tallet skal være større end 0.");
                    }
                } else {
                    System.out.println("Ugyldigt input, indtast et heltal!");
                    scanner.nextLine();
                }
            }

            // Opret array af LoanItem
            LoanItem[] items = new LoanItem[antal];

            // Indtast data for hver enhed
            for (int i = 0; i < antal; i++) {
                System.out.println("\nEnhed " + (i + 1) + " af " + antal);

                // Type
                String type = "";
                while (true) {
                    System.out.print("Indtast type (bog/video): ");
                    type = scanner.nextLine();

                    if (type.equalsIgnoreCase("bog") || type.equalsIgnoreCase("video")) {
                        break; // korrekt input
                    } else {
                        System.out.println("¿¿Que?? Skriv bog eller video");
                    }
                }

                // Titel
                System.out.print("Indtast titel: ");
                String title = scanner.nextLine();

                // Opret objekt og placer i arrayet
                if (type.equalsIgnoreCase("bog")) {
                    items[i] = new Bog(title);
                } else {
                    items[i] = new Video(title);
                }
            }

            // Udskriv resultat
            System.out.println("\n--- Ting du har stjålet fra La Biblioteca ---");
            for (int i = 0; i < items.length; i++) {
                System.out.println((i + 1) + ". " + items[i].getInfo());
            }

            scanner.close();
        }
    }

