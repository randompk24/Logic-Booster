import java.util.*;

public class mount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j + "\t");
            }

            for (int k = 1; k <= 2 * (n - i); k++) {
                System.out.print("\t");
            }

            if (i < n) {
                for (int l = i; l >= 1; l--) {
                    System.out.print(l + "\t");

                }
            } else {
                for (int m = i - 1; m >= 1; m--) {
                    System.out.print(m + "\t");

                }
            }

            System.out.println();
        }
    }

}
