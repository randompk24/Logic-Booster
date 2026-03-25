import java.util.Scanner;

public class sumevdig {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;

        
        for (; n > 0; n = n / 10) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                sum = sum + digit;
            }
            else{
                sum = sum + 0;
            }

        }
        System.out.println(sum);
    }

}
