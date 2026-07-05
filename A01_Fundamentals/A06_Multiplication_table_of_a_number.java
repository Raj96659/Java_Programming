package A01_Fundamentals;
import java.util.*;
public class A06_Multiplication_table_of_a_number {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for table printing : ");
        int n = sc.nextInt();

        for(int i = 1; i<=10; i++)
        {
            System.out.println(n+" x "+i+" = "+n*i);
        }
        sc.close();
    }
    
}
