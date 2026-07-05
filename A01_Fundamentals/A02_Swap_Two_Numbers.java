package A01_Fundamentals;
import java.util.*;
public class A02_Swap_Two_Numbers {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the two numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Before Swapping...");
        System.out.println("a : "+a+" b : "+b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping...");
        System.out.println("a : "+a+" b : "+b);

        sc.close();
    }
    
}
