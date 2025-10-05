package Parallel_Computing.Lab_02;

class myThread implements Runnable{
    public void run(){
        System.out.println("Thread Name: " + Thread.currentThread().getName());
        System.out.println("Thread Priority: " + Thread.currentThread().getPriority());
    }
}

public class Q_02 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new myThread(), "YourThread");
        t1.setPriority(Thread.NORM_PRIORITY);

        // start 
        t1.start();
    }
}
