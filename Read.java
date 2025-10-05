import java.io.*;
import java.util.*;

public class Read{
    public static void main(String[] args) {
        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(", ");
                
                // String line = sc.nextLine().trim();
                // if (line.isEmpty()) continue;

                // String[] parts = line.split("\\s+"); // split by spaces
                // int u = Integer.parseInt(parts[0]);
                // int v = Integer.parseInt(parts[1]);
                // int w = Integer.parseInt(parts[2]);

                // graph[u][v] = w;
                // graph[v][u] = w; // if undirected

                int[] arr = new int[parts.length];
                for(int i = 0; i < parts.length; ++i){
                    arr[i] = Integer.parseInt(parts[i]);
                }

                for(int i = 0; i < arr.length; ++i){
                    System.out.print(arr[i] + " ");
                }
            }
            sc.close();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Something went wrong!" + e);
        }

    }
}