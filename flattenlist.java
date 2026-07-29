import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter nested list: ");
        String input = scanner.nextLine();

        String cleaned = input.replace("[", "").replace("]", "");
        String result = "[" + cleaned + "]";

        System.out.println("Output: " + result);
        
        scanner.close();
    }
}
