package A02_Arrays;
import java.util.*;
public class A05_Reverse_array {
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

        System.out.print("Array after reversing is : ");
        for(int i = n-1 ; i>=0 ; i--)
        {
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    
}
