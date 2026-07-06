package A02_Arrays;
import java.util.*;
public class A02_Find_smallest_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.print("Enter the Array elements : ");
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = sc.nextInt(); 
        }

        int arrMin = arr[0];

        for(int i = 1 ; i < n ; i++)
        {
            if(arr[i] < arrMin)
            {
                arrMin = arr[i];
            }
        }
        System.out.println("Maximum element from array is : "+arrMin);

        sc.close();
    }
}
