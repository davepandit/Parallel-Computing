package Parallel_Computing.Lab_05;

import java.util.*;

public class ParallelQuickSort extends Thread {
    private int[] arr;
    private int low, high;

    public ParallelQuickSort(int[] arr, int low, int high) {
        this.arr = arr;
        this.low = low;
        this.high = high;
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low, j = high;

        while (i < j) {
            while (i <= high - 1 && arr[i] <= pivot) i++;
            while (j >= low + 1 && arr[j] > pivot) j--;
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
    }

    @Override
    public void run() {
        if (low < high) {
            int pIndex = partition(arr, low, high);

            ParallelQuickSort left = new ParallelQuickSort(arr, low, pIndex - 1);
            ParallelQuickSort right = new ParallelQuickSort(arr, pIndex + 1, high);

            left.start();
            right.start();

            try {
                left.join();
                right.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 6, 2, 5, 7, 9, 1, 3};
        int n = arr.length;

        System.out.println("Before Quick Sort:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        ParallelQuickSort sorter = new ParallelQuickSort(arr, 0, n - 1);
        sorter.start();
        try {
            sorter.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("After Quick Sort:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}
