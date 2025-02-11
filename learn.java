import java.util.Scanner;
public class learn {
    public static void main(String[] args){
        Scanner hi=new Scanner(System.in);
        System.out.println("Enter: ");
        String input=hi.nextLine();
        System.out.println(input);
        char first = input.charAt(0);
        char last = input.charAt(input.length() - 1);
        String result = last + input.substring(1, input.length() - 1) + first;
        System.out.println("Desired String: " + result);
        hi.close();

    }
}