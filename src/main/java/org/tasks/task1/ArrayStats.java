package org.tasks.task1;

import java.util.Arrays;

public class ArrayStats {
    public static void main(String[] args) {
        int n = 100;
        int[] arr = new int[n];
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * 100);
            sum += arr[i];
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }

        double avg = (double)sum / n;

        System.out.println(Arrays.toString(arr));
        System.out.printf("Min = %d%n", min);
        System.out.printf("Max = %d%n", max);
        System.out.printf("Average = %.2f%n", avg);
    }
}
