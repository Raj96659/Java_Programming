package A02_Arrays;
import java.util.*;
public class A04_Find_second_smallest_element {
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

        int smallest = Integer.MAX_VALUE;
        int sec_smallest = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] < smallest)
            {
                sec_smallest = smallest;
                smallest = arr[i];
            }
            else if(arr[i] > sec_smallest && arr[i]!=smallest)
            {
                sec_smallest = arr[i];
            }
        }
        System.out.println("Second smallest element from array is : "+sec_smallest);

        sc.close();
    }
    
}
