package campussystem.ui;

import java.util.Scanner;

/** Reads and checks keyboard input, so bad input never crashes the program. */
public class ConsoleInput {

    private final Scanner scanner = new Scanner(System.in);

    /** Shows a prompt and returns what the user typed, without spaces around it. */
    public String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) { // the input was closed, so there is nothing left to read
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    /** Keeps asking until the user types a whole number from 0 to max. */
    public int readChoice(int max) {
        while (true) {
            String text = readText("Choose an option: ");
            try {
                int choice = Integer.parseInt(text);
                if (choice >= 0 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // not a number: show the message below and ask again
            }
            System.out.println("Please enter a number from 0 to " + max + ".");
        }
    }

    public void pause() {
        readText("\nPress Enter to continue...");
    }
}
