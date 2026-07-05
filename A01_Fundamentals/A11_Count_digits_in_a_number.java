package A01_Fundamentals;

import java.util.*;

public class A11_Count_digits_in_a_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Count of digits in number is : 1");
            sc.close();
            return;
        }

        num = Math.abs(num);

        int count = 0;

        while (num > 0) {
            count++;
            num /= 10;
        }

        System.out.println("Count of digits in number is : " + count);

        sc.close();
    }
}