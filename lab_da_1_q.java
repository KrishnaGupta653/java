import java.util.Scanner;
public class lab_da_1_q {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = scanner.nextLine();

        if (input != null && !input.isEmpty()) {
            char lastChar = input.charAt(input.length() - 1);
            String result = lastChar + input + lastChar;
            System.out.println("Desired String: " + result);
        }
        else {
            System.out.println("Empty string.");
        }

        scanner.close();
    }
}




