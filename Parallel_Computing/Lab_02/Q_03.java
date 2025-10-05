package Parallel_Computing.Lab_02;

class printNumbers extends Thread{
    public void run(){
        for(int i = 1; i <= 5; ++i){
            System.out.print(i + " ");

            // sleep for a few time 
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("Some exception has occured: " + e);
            }
        }
    }
}

class printCharacters extends Thread{
    public void run(){
        for(char ch = 'A'; ch <= 'E'; ch++){
            System.out.print(ch + " ");

            // sleep for a few time
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("Some exception has occured: " + e);
            }
        }
    }
}

public class Q_03 {
    public static void main(String[] args) {
        new printNumbers().start();
        new printCharacters().start();
    }
}
