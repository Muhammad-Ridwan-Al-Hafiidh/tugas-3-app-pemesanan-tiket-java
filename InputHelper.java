import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static void printMainMenu() {
        System.out.println("\n=== Ticketing Menu ===");
        System.out.println("1. Add booking");
        System.out.println("2. Cancel booking");
        System.out.println("3. List bookings");
        System.out.println("4. List vehicles");
        System.out.println("5. List routes");
        System.out.println("0. Exit");
    }

    public static int nextInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public static String nextString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static void clearLine() {
        try { scanner.nextLine(); } catch (Exception e) { /* ignore */ }
    }
}
