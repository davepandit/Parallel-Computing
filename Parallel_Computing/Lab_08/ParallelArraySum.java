
package Parallel_Computing.Lab_08;

public class ParallelArraySum extends Thread {
    private int[] arr;
    private int start, end;
    private long partialSum = 0;

    public ParallelArraySum(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    public long getPartialSum() {
        return partialSum;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            partialSum += arr[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[1000];
        for (int i = 0; i < arr.length; i++) arr[i] = i + 1;

        int mid = arr.length / 2;
        ParallelArraySum t1 = new ParallelArraySum(arr, 0, mid);
        ParallelArraySum t2 = new ParallelArraySum(arr, mid, arr.length);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long totalSum = t1.getPartialSum() + t2.getPartialSum();
        System.out.println("Total Sum = " + totalSum);
    }
}

