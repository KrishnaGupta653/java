import java.util.Scanner;
public class lab_da_1_qb {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = scanner.nextLine();

        if (input != null && input.length() >= 2) {
            char first = input.charAt(0);
            char last = input.charAt(input.length() - 1);
            String result = last + input.substring(1, input.length() - 1) + first;
            System.out.println("Desired String: " + result);
        } 
        else {
            System.out.println("String should have at least 2 characters.");
        }
        scanner.close();
    }
}



