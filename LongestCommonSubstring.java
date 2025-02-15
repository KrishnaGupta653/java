import java.util.Scanner;

public class LongestCommonSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get matrix dimensions from user
        System.out.println("Enter number of rows:");
        int rows = sc.nextInt();
        System.out.println("Enter number of columns:");
        int cols = sc.nextInt();

        // Dynamically populate the 2D character array
        char[][] matrix = new char[rows][cols];
        System.out.println("Enter the characters row-wise:");
        for (int i = 0; i < rows; i++) {
            String rowInput = sc.next();
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rowInput.charAt(j);
            }
        }

        // Find longest common substring
        String longestSubstring = findLongestCommonSubstring(matrix);
        System.out.println("Longest common substring: " + longestSubstring);
    }

    private static String findLongestCommonSubstring(char[][] matrix) {
        String commonSubstring = "";

        if (matrix.length == 0) return commonSubstring;

        String firstRow = new String(matrix[0]);

        for (int len = firstRow.length(); len > 0; len--) {
            for (int start = 0; start <= firstRow.length() - len; start++) {
                String substring = firstRow.substring(start, start + len);

                boolean foundInAll = true;
                for (int i = 1; i < matrix.length; i++) {
                    String currentRow = new String(matrix[i]);
                    if (!currentRow.contains(substring)) {
                        foundInAll = false;
                        break;
                    }
                }

                if (foundInAll) {
                    return substring;
                }
            }
        }

        return commonSubstring;
    }
}
