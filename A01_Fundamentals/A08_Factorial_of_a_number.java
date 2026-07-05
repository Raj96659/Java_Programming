package A01_Fundamentals;

import java.util.*;

public class A08_Factorial_of_a_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            sc.close();
            return;
        }

        int num = n;
        long factorial = 1;

        while (n > 0) {
            factorial *= n;
            n--;
        }

        System.out.println("Factorial of " + num + " is: " + factorial);

        sc.close();
    }
}