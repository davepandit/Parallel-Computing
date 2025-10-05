// writing in a csv fileimport java.io.FileWriter;
// import java.io.IOException;

// public class WriteCSV {
//     public static void main(String[] args) {
//         String[][] data = {
//             {"Name", "Age", "City"},
//             {"Alice", "23", "Delhi"},
//             {"Bob", "30", "Mumbai"}
//         };

//         try (FileWriter writer = new FileWriter("output.csv")) {
//             for (String[] row : data) {
//                 writer.write(String.join(",", row));
//                 writer.write("\n");
//             }
//             System.out.println("Data written to output.csv");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }

import java.io.*;
public class Write {
    public static void main(String[] args) {
        try(PrintWriter pw = new PrintWriter("output.txt")){
            pw.println("This is some new text!");
            pw.println("This is the secod line!");
        }
        catch(Exception e){
            System.out.println("Something went wrong!" + e);
        }
    
    }
}
