package Parallel_Computing.Lab_07;

import java.util.concurrent.locks.ReentrantLock;

class Simulation {
    public final ReentrantLock printerLock = new ReentrantLock();
    public final ReentrantLock scannerLock = new ReentrantLock();

    // Deadlock scenario
    public void deadlock() {
        Runnable r1 = () -> {
            printerLock.lock();
            try {
                System.out.println("Thread-1 acquired Printer lock");
                Thread.sleep(50);
                scannerLock.lock();
                try {
                    System.out.println("Thread-1 acquired Scanner lock");
                } finally {
                    scannerLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                printerLock.unlock();
            }
        };

        Runnable r2 = () -> {
            scannerLock.lock();
            try {
                System.out.println("Thread-2 acquired Scanner lock");
                Thread.sleep(50);
                printerLock.lock();
                try {
                    System.out.println("Thread-2 acquired Printer lock");
                } finally {
                    printerLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                scannerLock.unlock();
            }
        };

        new Thread(r1).start();
        new Thread(r2).start();
    }

    // Fixed scenario (consistent lock order: Printer → Scanner)
    public void fixed() {
        Runnable r1 = () -> {
            printerLock.lock();
            try {
                System.out.println("Thread-1 acquired Printer lock");
                Thread.sleep(50);
                scannerLock.lock();
                try {
                    System.out.println("Thread-1 acquired Scanner lock safely");
                } finally {
                    scannerLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                printerLock.unlock();
            }
        };

        Runnable r2 = () -> {
            printerLock.lock(); // same order as r1
            try {
                System.out.println("Thread-2 acquired Printer lock");
                Thread.sleep(50);
                scannerLock.lock();
                try {
                    System.out.println("Thread-2 acquired Scanner lock safely");
                } finally {
                    scannerLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                printerLock.unlock();
            }
        };

        new Thread(r1).start();
        new Thread(r2).start();
    }
}

public class Q_01 {
    public static void main(String[] args) {
        Simulation sim = new Simulation();

        System.out.println("Deadlock scenario (may hang):");
        sim.deadlock();

        try { Thread.sleep(500); } catch (InterruptedException e) { }

        System.out.println("\nFixed scenario (no deadlock):");
        sim.fixed();
    }
}

