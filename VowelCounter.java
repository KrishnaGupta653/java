import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read the input string
        String input = scanner.nextLine();
        
        int vowelCount = 0;
        int co=0;
        String vowels = "aeiouAEIOU";
        
        char[] ch=input.toCharArray();
        for(char c:ch){
            for(char j:vowels.toCharArray()){
            if(c==j){
                co++;

            }}
            System.out.println(co);
        }
        // for (int i = 0; i < input.length(); i++) {
        //     char ch = input.charAt(i);
        //     if (vowels.indexOf(ch) != -1) {
        //         vowelCount++;
        //     }
        // }
        
        // Output the count of vowels
        System.out.println(vowelCount);
        
        scanner.close();
    }
}
