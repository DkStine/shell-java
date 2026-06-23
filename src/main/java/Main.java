import java.util.Scanner;
import java.util.Arrays;
import java.io.*;

public class Main {
    public static String type(String command) {
        String[] builtinCommandStrings = {"type", "echo", "exit"};

        // Obtain the path
        String pathValue = System.getenv("PATH");
        String[] pathDirs = pathValue.split(":");

        // Check if command is builtin and print
        if (Arrays.asList(builtinCommandStrings).contains(command)) {
            return command + " is a shell builtin";
        }

        for (int i = 0; i < pathDirs.length; i++) {
            File file = new File(pathDirs[i], command);

            if (file.canExecute() && file.isFile()) {
                return command + " is " + file.getAbsolutePath();
            }
        }

        return command + ": not found";
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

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
                System.out.println(type(command));
            } else {
                // Printing command not found
                System.out.println(input + ": command not found");
            }
    
        }

        scanner.close();
    }
}
