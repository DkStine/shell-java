import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("$ ");
    
            // Taking user input
            String command = scanner.nextLine();
    
            // Printing command not found
            System.out.println(command + ": command not found");
        }


    }
}
