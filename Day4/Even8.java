package Day4;

import java.util.Scanner;

public class Even8 {
    public static void main(String[] args) {
        int[] arr = { 12, 45, 8, 67, 23 };

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum number = " + max);

    }
}