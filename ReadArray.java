import java.io.*;
import java.util.*;

public class ReadArray {
    public static void main(String[] args) {
        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            while(sc.hasNext()){
                String line = sc.nextLine();
                // we need to parse the array 
                String[] parts = line.split(", ");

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
        }
    }
}
