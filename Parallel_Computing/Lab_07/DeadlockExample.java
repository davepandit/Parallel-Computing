package Parallel_Computing.Lab_07;

import java.util.concurrent.locks.ReentrantLock;

// this is same as the deadlock creation situation 
class Simulation{
    // this class contains two functions one mimics the deadlock and the other one is the fixed case
    public final ReentrantLock lock1 = new ReentrantLock();
    public final ReentrantLock lock2 = new ReentrantLock();

    public void deadlock(){
        Runnable r1 = () -> {
            lock1.lock();
            try {
                Thread.sleep(50);
                lock2.lock();
                try {
                    System.out.println("Thread-1 has accquired both the locks!");
                } catch (Exception e) {
                    // TODO: handle exception
                }
                finally{
                    lock2.unlock();
                }
            } catch (Exception e) {
                // TODO: handle exception
            }
            finally{
                lock1.unlock();
            }
        };

        Runnable r2 = () -> {
            lock2.lock();
            try {
                Thread.sleep(50);
                lock1.lock();
                try {
                    System.out.println("Thread-1 has accquired both the locks!");
                } catch (Exception e) {
                    // TODO: handle exception
                }
                finally{
                    lock1.unlock();
                }
            } catch (Exception e) {
                // TODO: handle exception
            }
            finally{
                lock2.unlock();
            }
        };

        new Thread(r1).start();
        new Thread(r2).start();
    }
}

public class DeadlockExample {
    public static void main(String[] args) {
        System.out.println("The system may lag to come out of deadlock!");
        Simulation sim = new Simulation();

        sim.deadlock(); // simulation for deadlock
    }
}
