import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        scanner.close();

        int previousDigit = 10;
        boolean isAscending = true;

        while (N > 0) {
            int currentDigit = N % 10;
            if (currentDigit > previousDigit) {
                isAscending = false;
                break;
            }
            previousDigit = currentDigit;
            N /= 10;
        }

        if (isAscending) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
