package Parallel_Computing.Lab_08;

import java.util.*;

class MatrixMultiplyThread extends Thread {
    private int row, col;
    private int[][] A, B, C;
    private int n;

    public MatrixMultiplyThread(int row, int col, int[][] A, int[][] B, int[][] C, int n) {
        this.row = row;
        this.col = col;
        this.A = A;
        this.B = B;
        this.C = C;
        this.n = n;
    }

    public void run() {
        int sum = 0;
        for (int k = 0; k < n; k++)
            sum += A[row][k] * B[k][col];
        C[row][col] = sum;
    }
}

public class MatrixMultiplication {
    public static void main(String[] args) throws InterruptedException {
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int rowsA = A.length, colsA = A[0].length, colsB = B[0].length;
        int[][] C = new int[rowsA][colsB];

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                Thread t = new MatrixMultiplyThread(i, j, A, B, C, colsA);
                threads.add(t);
                t.start();
            }
        }

        for (Thread t : threads)
            t.join();

        System.out.println("Result matrix:");
        for (int[] row : C)
            System.out.println(Arrays.toString(row));
    }
}

