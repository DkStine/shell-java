import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String[] builtinCommandStrings = {"type", "echo", "exit"};

        while (true) {
            System.out.print("$ ");
    
            // Taking user input
            String input = scanner.nextLine();

            // Handles exit
            if (input.equals("exit")) break;

            // Implements echo
            if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            } else if (input.startsWith("type ")) {
                String command = input.substring(5);

                // Check if command is builtin and print
                if (Arrays.asList(builtinCommandStrings).contains(command)) {
                    System.out.println(input.substring(5) + " is a shell builtin");
                } else {
                    // Printing command not found
                    System.out.println(input.substring(5) + ": command not found");
                }

            } else {
                // Printing command not found
                System.out.println(input + ": command not found");
            }
    
        }
    }
}
