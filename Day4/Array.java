package Day4;

import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        // int[] nums = new int[] { 1, 2, 3, 4, 5, 6 };
        /// System.out.println(nums[0]);
        // nums[2] = 100;
        // nums[3]++;
        // System.out.println(Arrays.toString(nums));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Input for idx %d :", i);
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
}
// package Day4;

import java.util.Scanner;

public class Even8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int evenSum = 0;
        int oddSum = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                evenSum += arr[i];
            } else {
                oddSum += arr[i];
            }
        }

        System.out.println("Sum of Even Numbers = " + evenSum);
        System.out.println("Sum of Odd Numbers = " + oddSum);

        sc.close();
    }
}}//
