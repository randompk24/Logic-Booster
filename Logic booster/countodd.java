import java.util.Scanner;

public class countodd {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;

        for(; n > 0; n = n / 10){
            int digit = n % 10;

            if(digit % 2 != 0){
                count++;
            }
        }

        System.out.println(count);
    }
    
}
