import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        System.out.print("$ ");

        // Taking user input
        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();

        // Printing command not found
        System.out.println(command + ": command not found");
    }
}
