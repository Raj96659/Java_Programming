package A01_Fundamentals;
import java.util.*;
public class A05_Check_leap_year {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year to check (leap/or not leap) : ");
        int year = sc.nextInt();

        if(year%400==0 || (year%4==0 && year%100!=0))
        {
            System.out.println(year+" is leap year..");
        }
        else
        {
            System.out.println(year+" is not leap year..");
        }

        sc.close();
    }
    
}
