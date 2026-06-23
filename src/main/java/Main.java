import java.util.Scanner;
import java.util.Arrays;
import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String[] builtinCommandStrings = {"type", "echo", "exit"};

        // Obtain the path
        String pathValue = System.getenv("PATH");
        String[] paths = pathValue.split(File.pathSeparator);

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
                // String globPattern = "glob:" + command;

                // Check if command is builtin and print
                if (Arrays.asList(builtinCommandStrings).contains(command)) {
                    System.out.println(input.substring(5) + " is a shell builtin");
                } else {
                    // Checking the directories in PATH to find executable
                    for (String strPath : paths) {
                        File dirPath = new File(strPath);
                        
                        FilenameFilter filter = new FilenameFilter() {
                            @Override
                            public boolean accept(File dir, String name) {
                                return name.startsWith(command);
                            }
                        };

                        File[] files = dirPath.listFiles(filter);

                        if (files != null) {
                            for (File file: files) {
                                if (file.canExecute() && file.isFile()) {
                                    System.out.println(command + " is " + file.getAbsolutePath());
                                }
                            }
                        } else {
                            System.out.println(command + ": not found");
                        }
                    }
                }
            } else {
                // Printing command not found
                System.out.println(input + ": command not found");
            }
    
        }
    }
}
