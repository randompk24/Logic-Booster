import java.util.Scanner;

public class armscheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        int org = n;
        int count = 0;
        int sum = 0;
        int d = 0;

        for (; n > 0; n = n / 10) {
            int digit = n % 10;
            count++;

            digit = d;

            
        }
         result += (int) Math.pow(d, count);
        sum = sum + sum ;
        
        if(sum == org){
            System.out.println(org + " is Armstrong Number");
        }
        else{
            System.out.println(org + " is not Armstrong Number");
        }

    }

}
