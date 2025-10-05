package Parallel_Computing.Lab_07;

import java.util.concurrent.locks.ReentrantLock;

// lets say there are two bank accounts and we need to transfer amounts from one to another safely using threads and locks 
class Account{
    private int balance;
    public final ReentrantLock lock = new ReentrantLock();

    public Account(int balance){
        this.balance = balance;
    } 

    void transfer(Account to, int amount){
        this.lock.lock();
        try {

            if(this.balance < amount){
                return;
            }
            Thread.sleep(50);
            to.lock.lock();
            try {
                // update the balance 
                this.balance -= amount;
                to.balance += amount;
                return;
            } catch (Exception e) {
                // TODO: handle exception
            }
            finally{
                to.lock.unlock();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        finally{
            this.lock.unlock();
        }
    }
}

public class BankingExample {
    public static void main(String[] args) {
        Account a = new Account(100);
        Account b = new Account(100);

        Runnable r = () -> {
            for(int i = 1; i <= 100; ++i){
                a.transfer(b, 5);
                b.transfer(a, i);
            }
        };

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        
    }
}
