import java.util.Scanner;

public class smallindig {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        int smallDigit = 9;

        for (; n > 0; n = n / 10) {
            int digit = n % 10;

            if (digit > smallDigit) {
            } else {
                smallDigit = digit;
            }
        }
        System.out.println(smallDigit + " is Smallest");
    }

}
