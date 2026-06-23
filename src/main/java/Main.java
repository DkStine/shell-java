import java.util.Scanner;
import java.util.Arrays;
import java.io.*;

public class Main {
    public static String isExecutable(String command) {
        // Obtain the path
        String pathValue = System.getenv("PATH");
        String[] pathDirs = pathValue.split(":");
        
        for (String path: pathDirs) {
            File file = new File(path, command);

            if (file.canExecute() && file.isFile()) {
                return file.getAbsolutePath();
            }
        }

        return "";
    }
    
    public static String type(String command) {
        String[] builtinCommandStrings = {"type", "echo", "exit"};

        // Check if command is builtin and print
        if (Arrays.asList(builtinCommandStrings).contains(command)) {
            return command + " is a shell builtin";
        }

        String exePath = isExecutable(command);
        if (exePath != null) {
            return command + " is " + exePath;
        }

        return command + ": not found";
    }

    public static void execute(String input) throws IOException {
        String[] inputArr = input.split(" ");
        
        Process process = Runtime.getRuntime().exec(inputArr);
        process.getInputStream().transferTo(System.out);
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
    
            // Taking user input
            String input = scanner.nextLine();

            String cmd = input.indexOf("") == -1 ? input : input.substring(0, input.indexOf(" "));
            String rem = input.indexOf("") == -1 ? "" : input.substring(input.indexOf(" ") + 1);

            // Handles exit
            if (cmd.equals("exit")) {
                break;
            } else if (cmd.equals("echo ")) {
                System.out.println(input.substring(5));
            } else if (cmd.equals("type ")) {
                String command = input.substring(5);
                System.out.println(type(command));
            } else if (isExecutable(cmd) != null) {
                execute(input);
            } else {
                System.out.println(cmd + ": command not found");
            }
    
        }

        scanner.close();
    }
}
