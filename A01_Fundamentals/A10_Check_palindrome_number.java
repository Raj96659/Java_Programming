package A01_Fundamentals;
import java.util.*;
public class A10_Check_palindrome_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int n = num;
        int rev = 0;
        while(num>0)
        {
            int r = num % 10;
            rev = rev*10 + r;
            num = num / 10;
        }

        if(n == rev)
        {
            System.out.println(n+" is pallindrome.");
        }
        else
        {
            System.out.println(n+" is not pallindrome.");
        }
        sc.close();

    }
}
