import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        int minOdd = 10;
        int maxEven = -1;

        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                if (digit > maxEven) {
                    maxEven = digit;
                }
            } else {
                if (digit < minOdd) {
                    minOdd = digit;
                }
            }

            n /= 10;
        }

        if (minOdd == 10) {
            System.out.println("There are no odd digits in the number.");
        } else {
            System.out.println(minOdd);
        }

        if (maxEven == -1) {
            System.out.println("There are no even digits in the number.");
        } else {
            System.out.println(maxEven);
        }
    }
}
