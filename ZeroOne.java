import java.util.Scanner;
public class ZeroOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no. of elements in array:");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of array (0/1):");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int l = 0;
        int r = arr.length - 1;
        while (l < r) {
            while (arr[l] == 0 && l < r) {
                l++;
            }
            while (arr[r] == 1 && l < r) {
                r--;
            }
            if (l < r) {
                arr[l] = 0;
                arr[r] = 1;
                l++;
                r--;
            }
        }
        System.out.print("Array output: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        scanner.close();
    }
}


