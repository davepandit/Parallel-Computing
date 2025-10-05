// How to take a matrix as an input 
// import java.io.*;
// import java.util.*;

// public class ReadMatrices {
//     public static void main(String[] args) {
//         int[][] A = null, B = null;

//         try (Scanner sc = new Scanner(new File("input.txt"))) {
//             int rows = sc.nextInt();
//             int cols = sc.nextInt();
//             A = new int[rows][cols];
//             B = new int[rows][cols];

//             // read matrix A
//             for (int i = 0; i < rows; i++)
//                 for (int j = 0; j < cols; j++)
//                     A[i][j] = sc.nextInt();

//             // skip separator if present
//             if (sc.hasNext("---")) sc.next();

//             // read matrix B
//             for (int i = 0; i < rows; i++)
//                 for (int j = 0; j < cols; j++)
//                     B[i][j] = sc.nextInt();

//         } catch (FileNotFoundException e) {
//             e.printStackTrace();
//         }

//         // verify input
//         System.out.println("Matrix A:");
//         for (int[] row : A) System.out.println(Arrays.toString(row));

//         System.out.println("Matrix B:");
//         for (int[] row : B) System.out.println(Arrays.toString(row));
//     }
// }

package Parallel_Computing.Lab_08;

public class ParallelMatrixAddition extends Thread {
    private int[][] A, B, C;
    private int row;

    public ParallelMatrixAddition(int[][] A, int[][] B, int[][] C, int row) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.row = row;
    }

    @Override
    public void run() {
        for (int j = 0; j < A[0].length; j++) {
            C[row][j] = A[row][j] + B[row][j];
        }
    }

    public static void main(String[] args) {
        int[][] A = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] B = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};
        int[][] C = new int[3][3];

        ParallelMatrixAddition[] threads = new ParallelMatrixAddition[A.length];
        for (int i = 0; i < A.length; i++) {
            threads[i] = new ParallelMatrixAddition(A, B, C, i);
            threads[i].start();
        }

        for (ParallelMatrixAddition t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Resultant Matrix:");
        for (int[] row : C) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}

