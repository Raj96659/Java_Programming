package A02_Arrays;

import java.util.Scanner;

public class A06_Sum_of_array_elements {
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

        int sum = 0;

        for(int i = 0; i<n; i++)
        {
            sum = sum + arr[i];
        }

        System.out.println("Summation of elements of array is : "+sum);

        sc.close();
    }
    
}
