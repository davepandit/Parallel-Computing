package Parallel_Computing.Lab_03;

class Counter{
    private int counter = 0;

    // increment
    public synchronized void increment(){
        counter++;
    }

    // return counter
    public int getCounter(){
        return counter;
    }
}

class MyThread extends Thread{
    private Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;
    }

    public void run(){
        for(int i = 1; i <= 1000; ++i){
            counter.increment();
        }
    }
}

public class Q_01 {
    public static void main(String[] args) {
        Counter counter = new Counter();

        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            // TODO: handle exception
        }


        System.out.println("The final count is: " + counter.getCounter());
    }
}
