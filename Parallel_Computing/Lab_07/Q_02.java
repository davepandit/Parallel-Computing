package Parallel_Computing.Lab_07;

import java.util.concurrent.locks.ReentrantLock;

class Simulation {
    public final ReentrantLock accountsLock = new ReentrantLock();
    public final ReentrantLock customersLock = new ReentrantLock();

    // Deadlock scenario
    public void deadlock() {
        Runnable transactionA = () -> {
            accountsLock.lock();
            try {
                System.out.println("Transaction A locked Accounts table");
                Thread.sleep(50);
                customersLock.lock();
                try {
                    System.out.println("Transaction A locked Customers table");
                } finally {
                    customersLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                accountsLock.unlock();
            }
        };

        Runnable transactionB = () -> {
            customersLock.lock();
            try {
                System.out.println("Transaction B locked Customers table");
                Thread.sleep(50);
                accountsLock.lock();
                try {
                    System.out.println("Transaction B locked Accounts table");
                } finally {
                    accountsLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                customersLock.unlock();
            }
        };

        new Thread(transactionA).start();
        new Thread(transactionB).start();
    }

    // Fixed scenario (consistent lock order: Accounts → Customers)
    public void fixed() {
        Runnable transactionA = () -> {
            accountsLock.lock();
            try {
                System.out.println("Transaction A locked Accounts table");
                Thread.sleep(50);
                customersLock.lock();
                try {
                    System.out.println("Transaction A locked Customers table safely");
                } finally {
                    customersLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                accountsLock.unlock();
            }
        };

        Runnable transactionB = () -> {
            accountsLock.lock(); // same order as Transaction A
            try {
                System.out.println("Transaction B locked Accounts table");
                Thread.sleep(50);
                customersLock.lock();
                try {
                    System.out.println("Transaction B locked Customers table safely");
                } finally {
                    customersLock.unlock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                accountsLock.unlock();
            }
        };

        new Thread(transactionA).start();
        new Thread(transactionB).start();
    }
}

public class Q_02 {
    public static void main(String[] args) {
        Simulation sim = new Simulation();

        System.out.println("Deadlock scenario (may hang):");
        sim.deadlock();

        try { Thread.sleep(500); } catch (InterruptedException e) { }

        System.out.println("\nFixed scenario (no deadlock):");
        sim.fixed();
    }
}
