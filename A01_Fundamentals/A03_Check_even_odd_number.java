package A01_Fundamentals;
import java.util.*;
public class A03_Check_even_odd_number {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check even or odd : ");
        int n = sc.nextInt();

        if(n%2==0)
        {
            System.out.println(n+" is even number.");
        }
        else
        {
            System.out.println(n+" is odd number.");
        }
        sc.close();
    }
    
}
