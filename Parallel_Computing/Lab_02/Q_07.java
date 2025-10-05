package Parallel_Computing.Lab_02;

class DaemonThread extends Thread {
    public void run() {
        while (true) {
            System.out.println("Daemon thread running...");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Daemon thread interrupted: " + e);
            }
        }
    }
}

public class Q_07 {
    public static void main(String[] args) {
        DaemonThread t = new DaemonThread();
        t.setDaemon(true); // this becomes a daemon thread, which will continue running in the background till the main thread finish its execution
        t.start();

        // this will be carried on by the main thread
        for(int i = 0; i < 5; ++i){
            System.out.println("Main Thread: " + i);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("Something went wrong!");
            }
        }

        System.out.println("Main thread execution is finished and so is the daemon thread!");

    }
}
