import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long N = scanner.nextLong();
        scanner.close();

        long originalNumber = N;
        int evenDigitCount = 0;

        while (N > 0) {
            int digit = (int) (N % 10);
            if (digit % 2 == 0) {
                evenDigitCount++;
            }
            N /= 10;
        }

        if (evenDigitCount == 0) {
            System.out.println("There are no even digits in the number.");
        } else {
            if (originalNumber % evenDigitCount == 0) {
                System.out.println("It is a divisor of the original number.");
            } else {
                System.out.println("It is not a divisor of the original number.");
            }
        }
    }
}
