package A01_Fundamentals;
import java.util.*;
public class A04_Largest_of_three_numbers {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the three numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>b && a>c)
        {
            System.out.println(a+" is greater then "+b+" and "+c);
        }
        else if(b>a && b>c)
        {
            System.out.println(b+" is greater then "+a+" and "+c);
        }
        else
        {
            System.out.println(c+" is greater then "+a+" and "+b);
        }
        sc.close();
    }
    
}
