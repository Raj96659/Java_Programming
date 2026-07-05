package A01_Fundamentals;
import java.util.*;
public class A12_Sum_of_digits {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int Sum = 0;
        while(num>0)
        {
            int r = num % 10;
            Sum = Sum + r;
            num = num / 10;
        }
        System.out.println("Summation of digits is : "+Sum);

        sc.close();
    }
}
