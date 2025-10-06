import java.io.*;
import java.util.*;

public class ReadMatrix{
    public static void main(String[] args) {
        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            while(sc.hasNext()){
                int rows = sc.nextInt();
                int cols = sc.nextInt();

                System.out.println("Rows: " + rows + " and Cols: " + cols);

                int[][] grid1 = new int[rows][cols];
                int[][] grid2 = new int[rows][cols];

                // input the matrix
                for(int i = 0; i < rows; ++i){
                    for(int j = 0; j < cols; ++j){
                        grid1[i][j] = sc.nextInt();
                    }
                }

                for(int i = 0; i < rows; ++i){
                    for(int j = 0; j < cols; ++j){
                        grid2[i][j] = sc.nextInt();
                    }
                }

                // now print the matrix
                for(int[] row : grid1){
                    for(int val : row){
                        System.out.print(val + " ");
                    }
                    System.out.println("\n");
                }

                System.out.println("This is the second matrix!");
                for(int[] row : grid2){
                    for(int val : row){
                        System.out.print(val + " ");
                    }
                    System.out.println("\n");
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}