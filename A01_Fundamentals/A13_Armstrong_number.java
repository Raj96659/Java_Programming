package A01_Fundamentals;
import java.util.*;
public class A13_Armstrong_number {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check : ");
        int n = sc.nextInt();
        int original = n;
        int count = Integer.toString(Math.abs(n)).length();
        int arm = 0;

        if (n < 0) {
            System.out.println("Negative numbers cannot be Armstrong numbers.");
            sc.close();
            return;
        }

        while(n>0)
        {
            int r = n % 10;
            arm = arm + (int)Math.pow(r,count);
            n = n / 10;
        }

        if(arm==original)
        {
            System.out.println(original+" is Armstrong Number");
        }
        else
        {
            System.out.println(original+" is not a armstrong number");
        }
        sc.close();
    }
    
}
