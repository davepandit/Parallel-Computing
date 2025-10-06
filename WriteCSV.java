import java.io.*;
import java.util.*;

public class WriteCSV {
    public static void main(String[] args) {
        try(FileWriter fw = new FileWriter("output.csv")){
            fw.append("12, 12, 12");
            fw.flush();
            System.out.println("Writing success!");
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}


// import java.io.*;

// public class ReadMatrixFromCSV {
//     public static void main(String[] args) {
//         String filePath = "input.csv";

//         try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//             // Read first line: rows and columns
//             String[] dims = br.readLine().split(",");
//             int rows = Integer.parseInt(dims[0].trim());
//             int cols = Integer.parseInt(dims[1].trim());

//             int[][] matrix = new int[rows][cols];

//             // Read matrix values
//             for (int i = 0; i < rows; i++) {
//                 String line = br.readLine();
//                 String[] values = line.split(",");

//                 for (int j = 0; j < cols; j++) {
//                     matrix[i][j] = Integer.parseInt(values[j].trim());
//                 }
//             }

//             // Print matrix
//             System.out.println("Matrix read from CSV:");
//             for (int[] row : matrix) {
//                 for (int val : row) {
//                     System.out.print(val + " ");
//                 }
//                 System.out.println();
//             }

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }
