import java.util.Scanner;

public class digital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the length of the array:");
        int arrayLength = scanner.nextInt();
        int[] array = new int[arrayLength];

        System.out.println("Enter elements:");
        for (int index = 0; index < arrayLength; index++) {
            array[index] = scanner.nextInt();
        }
        int length = array.length;
        int zeroIndex = 0;
        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            if (array[currentIndex] == 0) {
                int temp = array[zeroIndex];
                array[zeroIndex] = array[currentIndex];
                array[currentIndex] = temp;
                zeroIndex++;
            }
        }
        System.out.println("Rearranged array:");
        for (int index = 0; index < length; index++) {
            System.out.print(array[index] + " ");
        }

        scanner.close();
    }
}
