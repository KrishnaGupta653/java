import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int i = sc.nextInt();
        int s = 0;

        int l=i%10;

        while (i > 0) {
            int d = i % 10;  // Get the last digit
            s = s + d;  // Build the reversed number
            i = i / 10;      // Remove the last digit
        }
        int n=sc.nextInt();
        input.close();
        int p=9;
        int k=0;
        while(n>0){
            int c=n%10;
            if(c>p){
                k++;
                break;
            }
           p=c;
           n=n/10;
        }
        System.out.println("Reversed number: " + s);
    }
}