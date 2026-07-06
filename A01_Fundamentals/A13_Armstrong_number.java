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
        int Arm = 0;

        while(n>0)
        {
            int r = n % 10;
            Arm = Arm + (int)Math.pow(r,count);
            n = n / 10;
        }

        if(Arm==original)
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
