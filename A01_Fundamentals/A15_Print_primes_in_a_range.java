package A01_Fundamentals;
import java.util.*;
public class A15_Print_primes_in_a_range {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Till what number you want prime numbers to be printed : ");
        int n = sc.nextInt();

        for(int i = 2 ; i <= n ; i++)
        {
            boolean isPrime = true;
            for(int j = 2 ; j <= Math.sqrt(i) ; j++)
            {
                if(i%j==0)
                {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime)
            {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
