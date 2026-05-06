import java.util.Scanner;

public class FrancoActivity3 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Input message
        System.out.print("Enter a message: ");
        String message = scan.nextLine();

        // Character analysis
        int letters = 0, digits = 0, uppercase = 0, lowercase = 0;
        int spaces = 0, special = 0;

        for (int i = 0; i < message.length(); i++) {
            char ch = message.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
                if (Character.isUpperCase(ch)) uppercase++;
                if (Character.isLowerCase(ch)) lowercase++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isWhitespace(ch)) {
                spaces++;
            } else {
                special++;
            }
        }

        System.out.println("\n--- Character Analysis ---");
        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("Lowercase: " + lowercase);
        System.out.println("Spaces: " + spaces);
        System.out.println("Special Characters: " + special);

        String cleanedMessage = message.trim().replace("  ", " ");
        String lowerMessage = cleanedMessage.toLowerCase();
        String[] words = cleanedMessage.split(" ");

        System.out.println("\n--- String Processing ---");
        System.out.println("Cleaned Message: " + cleanedMessage);
        System.out.println("Word Count: " + words.length);
        System.out.println("Message Length: " + cleanedMessage.length());

        if (lowerMessage.contains("bad")) {
            System.out.println("Banned word detected!");
        } else {
            System.out.println("No banned word detected.");
        }


        StringBuilder sb = new StringBuilder(cleanedMessage);
        int choice = 0;

            while (choice != 7) {

                System.out.println("=======================");
                System.out.println("1. Append Text");
                System.out.println("2. Insert Text");
                System.out.println("3. Delete Text");
                System.out.println("4. Reverse Text");
                System.out.println("5. Replace Word");
                System.out.println("6. Convert to Title Case");
                System.out.println("7. Exit");
                System.out.print("Choose Choice: ");

                if (!scan.hasNextInt()) {
                    System.out.println("Sorry! You are allowed to choose te corresponding number only of the menu.");
                    scan.nextLine();
                    continue;
                }

                choice = scan.nextInt();
                scan.nextLine();

                if (choice < 1 || choice > 7) {
                    System.out.println("Enter numbers from 1 - 7 only");
                    continue;
                }

                if (choice == 1) {
                    System.out.print("Enter text to append: ");
                    sb.append(scan.nextLine());
                    System.out.println("Updated Text: " + sb);

                } else if (choice == 2) {
                    System.out.print("Enter index: ");
                    int index = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter text to insert: ");
                    sb.insert(index, scan.nextLine());
                    System.out.println("Updated Text: " + sb);

                } else if (choice == 3) {
                    System.out.print("Enter start index: ");
                    int start = scan.nextInt();
                    System.out.print("Enter end index: ");
                    int end = scan.nextInt();
                    scan.nextLine();
                    sb.delete(start, end);
                    System.out.println("Updated Text: " + sb);

                } else if (choice == 4) {
                    sb.reverse();
                    System.out.println("Reversed Text: " + sb);

                } else if (choice == 5) {
                    System.out.print("Enter word to replace: ");
                    String oldWord = scan.nextLine();
                    System.out.print("Enter new word: ");
                    String newWord = scan.nextLine();

                    String temp = sb.toString().replace(oldWord, newWord);
                    sb.setLength(0);
                    sb.append(temp);
                    System.out.println("Updated Text: " + sb);

                } else if (choice == 6) {
                    String[] titleWords = sb.toString().toLowerCase().split(" ");
                    sb.setLength(0);

                    for (String w : titleWords) {
                        if (w.length() > 0) {
                            sb.append(Character.toUpperCase(w.charAt(0)))
                                    .append(w.substring(1))
                                    .append(" ");
                        }
                    }
                    System.out.println("Title Case Text: " + sb.toString().trim());

                } else if (choice == 7) {
                    System.out.println("Exiting program...");
                }

                System.out.println("Text: " +sb);
            }

        scan.close();
    }
}
