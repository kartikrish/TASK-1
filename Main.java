
public class Main {

    public static void main(String[] args) {
        // 1. Display a success message to the console
        System.out.println("Hello! My Java environment is ready.");

        // 2. Handling Command-line Arguments (Requirement #7)
        // If you run: java Main kartik krish
        // "kartik krish" will be stored in args[0].
        if (args.length > 0) {
            // Print the first argument passed through the terminal
            System.out.println("Welcome, " + args[0]);
        } else {
            // Message to show if no name was provided in the terminal
            System.out.println("No arguments were provided.");
        }
    }
}