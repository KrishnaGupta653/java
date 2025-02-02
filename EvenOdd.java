import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of elements in array:");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int even = 0;
        int odd = 0;
        for (int i = 0; i < n; i++){
            if (arr[i] % 2 == 0) {
                even++;
            } 
            else {
                odd++;
            }
        }
        System.out.println("Number of even integers: " + even);
        System.out.println("Number of odd integers: " + odd);
        scanner.close();
    }
}

