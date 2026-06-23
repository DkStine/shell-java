import java.util.Scanner;
import java.util.Arrays;
import java.io.*;

public class Main {
    public static String getExecutable(String command) {
        // Obtain the path
        String pathValue = System.getenv("PATH");
        String[] pathDirs = pathValue.split(":");
        
        for (String path: pathDirs) {
            File file = new File(path, command);

            if (file.canExecute() && file.isFile()) {
                return file.getAbsolutePath();
            }
        }

        return null;
    }
    
    public static String type(String command) {
        String[] builtinCommandStrings = {"type", "echo", "exit"};

        // Check if command is builtin and print
        if (Arrays.asList(builtinCommandStrings).contains(command)) {
            return command + " is a shell builtin";
        }

        String exePath = getExecutable(command);
        if (exePath != null) {
            return command + " is " + exePath;
        }

        return command + ": not found";
    }

    public static void execute(String input) {
        try {
            Process process = Runtime.getRuntime().exec(input.split(" "));
            process.getInputStream().transferTo(System.out);
            
        } catch (IOException e) {
            e.getStackTrace();
        }
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
    
            // Taking user input
            String input = scanner.nextLine();

            String cmd = input.indexOf(" ") == -1 ? input : input.substring(0, input.indexOf(" "));
            String rem = input.indexOf(" ") == -1 ? "" : input.substring(input.indexOf(" ") + 1);

            // Handles exit
            if (cmd.equals("exit")) {
                break;
            } else if (cmd.equals("echo")) {
                System.out.println(rem);
            } else if (cmd.equals("type")) {
                System.out.println(type(rem));
            } else if (getExecutable(cmd) != null) {
                execute(input);
            } else {
                System.out.println(cmd + ": command not found");
            }
    
        }

        scanner.close();
    }
}
