package A02_Arrays;
import java.util.*;
public class A08_Count_even_and_odd_numbers {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter the Array elements : ");
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = sc.nextInt();
        }

        int even = 0;
        int odd = 0;

        for(int i = 0 ; i < n ; i++)
        {
            if(arr[i]%2==0)
            {
                even++;
            }
            else
            {
                odd++;
            }
        }
        System.out.println("Even count is : "+even+" and odd count is : "+odd);

        sc.close();
    }
    
}
