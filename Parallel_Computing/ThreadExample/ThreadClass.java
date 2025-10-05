package Parallel_Computing.ThreadExample;

class myThread extends Thread {
    public void run(){
        for(int i = 0; i < 5; ++i){
            System.out.println("This is a message!");
        }
    }
}

public class ThreadClass{
    public static void main(String[] args){
        myThread t1 = new myThread(); // this is thread one

        t1.start();
    }
}
