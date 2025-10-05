package Parallel_Computing.ThreadExample;

class myThread implements Runnable{
    public void run(){
        System.out.println("This is the new thread!");
    }
}

public class InterfaceClass {
    public static void main(String[] args){
        Thread t1 = new Thread(new myThread());
        t1.start();
    }
}
