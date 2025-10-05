package Parallel_Computing.Lab_07;

class LoggingTask extends Thread {
    public void run() {
        while (!isInterrupted()) {
            System.out.println("com.example.UserService – User 'john.doe' attempted to access unauthorized resource /admin/settings");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Catched exception!");
                interrupt(); // reassert interrupt status
            }
        }
        System.out.println("Logging task has been stopped by the firewall.");
    }
}

public class Q_10 {
    public static void main(String[] args) {
        LoggingTask backgroundTask = new LoggingTask();

        System.out.println("Starting background logging task...");
        backgroundTask.start();

        try {
            Thread.sleep(2000); // simulate firewall wait
        } catch (InterruptedException e) {
            System.out.println("Catched from main!");
            Thread.currentThread().interrupt();
        }

        System.out.println("Firewall thread is now interrupting the logging task...");
        backgroundTask.interrupt();
    }
}
