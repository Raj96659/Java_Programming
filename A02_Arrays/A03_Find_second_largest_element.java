package A02_Arrays;
import java.util.*;
public class A03_Find_second_largest_element {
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

        int largest = Integer.MIN_VALUE;
        int sec_largest = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] > largest)
            {
                sec_largest = largest;
                largest = arr[i];
            }
            else if(arr[i] > sec_largest && arr[i]!=largest)
            {
                sec_largest = arr[i];
            }
        }
        System.out.println("Second Largest element from array is : "+sec_largest);

        sc.close();
    }
    
}
