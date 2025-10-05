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
