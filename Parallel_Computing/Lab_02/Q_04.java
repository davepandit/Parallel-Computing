package Parallel_Computing.Lab_02;

class printNumbers extends Thread{
    public void run(){
        for(int i = 1; i <= 5; ++i){
            System.out.println("Hello");

            try{
                Thread.sleep(2000);
            }
            catch(Exception e){
                System.out.println("Some exception has occured: " + e);
            }
        }
    }
}

public class Q_04 {
    public static void main(String[] args) {
        new printNumbers().start();
    }
}
