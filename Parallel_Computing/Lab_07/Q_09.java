package Parallel_Computing.Lab_07;

import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    private int balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public void deposit(int amount) {
        lock.lock();
        try {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited " + amount + ", Balance: " + balance);
        } finally {
            lock.unlock();
        }
    }

    public void withdraw(int amount) {
        lock.lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ", Balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " tried to withdraw " + amount + " but insufficient funds.");
            }
        } finally {
            lock.unlock();
        }
    }
}

public class Q_09 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(100);

        Thread depositThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                account.deposit(20);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "DepositThread");

        Thread withdrawThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                account.withdraw(15);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "WithdrawThread");

        depositThread.start();
        withdrawThread.start();

        depositThread.join();
        withdrawThread.join();
    }
}
