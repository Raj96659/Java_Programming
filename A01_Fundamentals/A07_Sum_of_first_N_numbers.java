package A01_Fundamentals;
import java.util.*;
public class A07_Sum_of_first_N_numbers {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the N number : ");
        int n = sc.nextInt();
        int Sum = 0;
        for(int i=0;i<=n;i++)
        {
            Sum = Sum + i;
        }

        System.out.println("Sum of "+n+" natural numbers is : "+Sum);

        sc.close();
    }
}
