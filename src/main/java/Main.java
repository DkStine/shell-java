import java.util.Scanner;
import java.util.Arrays;
import java.io.*;

public class Main {
    public static String isExecutable(String command) {
        // Obtain the path
        String pathValue = System.getenv("PATH");
        String[] pathDirs = pathValue.split(":");
        
        for (int i = 0; i < pathDirs.length; i++) {
            File file = new File(pathDirs[i], command);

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

    public static void execute(String input) {
        String[] inArr = input.split(" ");
        String[] commArr = {inArr[0]};

        String[] inputArr = new String[commArr.length + inArr.length];

        System.arraycopy(commArr, 0, inputArr, 0, commArr.length);
        System.arraycopy(inArr, 0, inputArr, commArr.length, inArr.length);
        
        for (String arg: inputArr) {
            System.out.print(arg + ", ");
        }

        String exePath = isExecutable(inputArr[0]);
        System.out.println("Exe path: " + exePath);
        if (exePath != null) {
            ProcessBuilder pb = new ProcessBuilder(inputArr);

            try {
                Process process = pb.start();
                int exitCode = process.waitFor();
            System.out.println("Finished with exit code: " + exitCode);
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println(input + ": command not found");
        }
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
                execute(input);
            }
    
        }

        scanner.close();
    }
}
