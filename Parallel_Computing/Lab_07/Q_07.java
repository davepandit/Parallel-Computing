package Parallel_Computing.Lab_07;

class MyThread extends Thread{
    public void run(){
        for(int i = 0; i < 4; ++i){
            try {
                System.out.println("Print something!!");
                Thread.sleep(2000);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }
}

public class Q_07 {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        
        t.start();
    }
}
