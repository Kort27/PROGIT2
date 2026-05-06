import java.io.*;
import java.util.Scanner;

@SuppressWarnings("WrongPackageStatement")
public class FrancoActivity1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        File file = new File("student-info.txt");

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add student data");
            System.out.println("2. View all student data");
            System.out.println("3. Exit");

            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    addStudentData(file, scan);
                    break;

                case 2:
                    viewStudentData(file);
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (true);
    }

    public static void addStudentData(File file, Scanner scanner) {
        try {
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File created: " + file.getName());
            }

            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter student address: ");
            String address = scanner.nextLine();

            int age = -1;
            while (age <= 0) {
                System.out.print("Enter student age: ");
                if (scanner.hasNextInt()) {
                    age = scanner.nextInt();
                    scanner.nextLine();
                    if (age <= 0) {
                        System.out.println("Age must be a positive number.");
                    }
                } else {
                    System.out.println("Invalid input. Age must be a number.");
                    scanner.nextLine();
                }
            }

            System.out.print("Enter student phone number: ");
            String phoneNumber = scanner.nextLine();

            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
            bufferedWriter.write("Name: " + name);
            bufferedWriter.newLine();
            bufferedWriter.write("Address: " + address);
            bufferedWriter.newLine();
            bufferedWriter.write("Age: " + age);
            bufferedWriter.newLine();
            bufferedWriter.write("Phone Number: " + phoneNumber);
            bufferedWriter.newLine();
            bufferedWriter.write("---------------");
            bufferedWriter.newLine();
            bufferedWriter.close();

            System.out.println("Student data added successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
        }
    }

    public static void viewStudentData(File file) {
        try {
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                String line;
                System.out.println("\nStudent Data in File:");
                while ((line = bufferedReader.readLine()) != null) {
                    System.out.println(line);
                }
                bufferedReader.close();
            } else {
                System.out.println("No data found. File does not exist.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
        }
    }
}
