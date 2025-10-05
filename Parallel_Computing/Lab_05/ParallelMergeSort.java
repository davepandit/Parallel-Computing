package Parallel_Computing.Lab_05;

import java.util.*;

public class ParallelMergeSort extends Thread {
    private int[] arr;
    private int low, high;

    public ParallelMergeSort(int[] arr, int low, int high) {
        this.arr = arr;
        this.low = low;
        this.high = high;
    }

    private void merge(int[] arr, int low, int mid, int high) {
        List<Integer> temp = new ArrayList<>();
        int left = low, right = mid + 1;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) temp.add(arr[left++]);
            else temp.add(arr[right++]);
        }
        while (left <= mid) temp.add(arr[left++]);
        while (right <= high) temp.add(arr[right++]);

        for (int i = low; i <= high; i++) arr[i] = temp.get(i - low);
    }

    @Override
    public void run() {
        if (low >= high) return;
        int mid = (low + high) / 2;

        ParallelMergeSort leftSorter = new ParallelMergeSort(arr, low, mid);
        ParallelMergeSort rightSorter = new ParallelMergeSort(arr, mid + 1, high);

        leftSorter.start();
        rightSorter.start();

        try {
            leftSorter.join();
            rightSorter.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        merge(arr, low, mid, high);
    }

    public static void main(String[] args) {
        int[] arr = {9, 4, 7, 6, 3, 1, 5};
        int n = arr.length;

        System.out.println("Before Sorting:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        ParallelMergeSort sorter = new ParallelMergeSort(arr, 0, n - 1);
        sorter.start();
        try {
            sorter.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("After Sorting:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}

