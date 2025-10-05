package Parallel_Computing.Lab_02;

class myRunnable implements Runnable{
    public void run(){
        System.out.println("Thread name: " + Thread.currentThread().getName() + "    " + Thread.currentThread().getPriority());
    }
}

public class Q_05 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new myRunnable(), "MaxPriority");
        Thread t2 = new Thread(new myRunnable(), "MinPriority");
        Thread t3 = new Thread(new myRunnable(), "NormPriority");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}
