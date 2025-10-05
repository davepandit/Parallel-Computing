package Parallel_Computing.Lab_02;

class MyThread extends Thread{
    public void run(){
        for(int i = 1; i <= 3; ++i){
            System.out.println("Child thread: " + i);

            try{
                Thread.sleep(1000);
            }
            catch(Exception e){
                System.out.println("Some exception occured: " + e);
            }
        }
    }
}

public class Q_06 {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start(); // maine child thread ko kaam pe laga diya, but the main thread is sill free and that can work apne hisaab s, but i dont want him to work rather what i want him to do is to wait till the child thread finish its job

        try {
            t.join(); // main thread waits till this thread completes execution
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Something went wrong: " + e);
        }

        System.out.println("Child thread's job finished and main thread resumes!");
    }
}
