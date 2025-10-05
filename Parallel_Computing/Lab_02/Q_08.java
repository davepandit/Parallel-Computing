package Parallel_Computing.Lab_02;

class BankAccount{
    private int balance = 1000;

    public synchronized void withdraw(int amount){
        if(balance >= amount){
            System.out.println(Thread.currentThread().getName() + " withdrawing: " + amount);
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " new balance: " + balance);
        }
        else{
            System.out.println(Thread.currentThread().getName() + " insufficient fund");
        }
    }
}

class withdraw extends Thread{
    // user defined data type
    private BankAccount account;
    private int amount;

    public withdraw(BankAccount account, int amount){
        this.account = account;
        this.amount = amount;
    }

    public void run(){
        for(int i = 0; i < 3; ++i){
            account.withdraw(amount);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }

}

public class Q_08 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        withdraw t1 = new withdraw(account, 400);
        withdraw t2 = new withdraw(account, 700);

        // set name 
        t1.setName("Thread-1");
        t2.setName("Thread-2");

        // start 
        t1.start();
        t2.start();
    }
}
