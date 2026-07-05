package A01_Fundamentals;
import java.util.*;

public class A09_Reverse_a_number {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number for reversing: ");
        int n = sc.nextInt();

        int num = n;
        int rev = 0;

        boolean isNegative = false;

        if (n < 0) {
            isNegative = true;
            n = -n;
        }

        while (n > 0) {
            int r = n % 10;
            rev = rev * 10 + r;
            n = n / 10;
        }

        if (isNegative) {
            rev = -rev;
        }

        System.out.println("Reverse of " + num + " is : " + rev);

        sc.close();
    }
}