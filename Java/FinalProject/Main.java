package FinalProject;


import java.util.Scanner;

public class Main {

    // Encrypt a message
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        shift = Math.floorMod(shift, 26);

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + shift) % 26);
            } else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            }

            result.append(ch);
        }

        return result.toString();
    }

    // Decrypt a message
    public static String decrypt(String text, int shift) {
        return encrypt(text, -Math.floorMod(shift, 26));
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================");
        System.out.println("  Caesar Cipher Program");
        System.out.println("==========================");

        while (true) {
            System.out.println("\n1. Encrypt a message");
            System.out.println("2. Decrypt a message");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            }

            if (!choice.equals("1") && !choice.equals("2")) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            System.out.print("Enter your message: ");
            String message = scanner.nextLine();

            System.out.print("Enter shift value: ");
            int shift;

            try {
                shift = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
                continue;
            }

            if (choice.equals("1")) {
                String encrypted = encrypt(message, shift);
                System.out.println("Encrypted message: " + encrypted);
            } else {
                String decrypted = decrypt(message, shift);
                System.out.println("Decrypted message: " + decrypted);
            }
        }

        scanner.close();
    }
}
