package A01_Fundamentals;
import java.util.*;
public class A14_Prime_number_check {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check : ");
        int n = sc.nextInt();

        boolean is_prime = true;

        if(n<=1)
        {
            System.out.println("Prime number cannot be defined");
            sc.close();
            return;
        }

        for(int i = 2 ; i <= Math.sqrt(n) ; i++)
        {
            if(n%i==0)
            {
                is_prime = false;
                break;
            }
        }

        if(is_prime)
        {
            System.out.println(n+" is prime number.");
        }
        else
        {
            System.out.println(n+" is not prime number");
        }
        sc.close();
    }
    
}
