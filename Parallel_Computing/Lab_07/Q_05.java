package Parallel_Computing.Lab_07;

class printEvenNumbers extends Thread{
    public void run(){
        for(int i = 2; i <= 20; i = i + 2){
            System.out.println("Even Number: " + i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }
}

class printOddNumbers extends Thread{
    public void run(){
        for(int i = 1; i <= 19; i = i + 2){
            System.out.println("Odd Number: " + i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }
}
public class Q_05 {
    public static void main(String[] args) {
        new printEvenNumbers().start();
        new printOddNumbers().start();
    }
}
