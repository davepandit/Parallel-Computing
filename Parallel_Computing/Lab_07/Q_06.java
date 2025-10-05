package Parallel_Computing.Lab_07;

class PaymentProcessing extends Thread {
    public void run() {
        System.out.println("Payment Processing running with priority: " + Thread.currentThread().getPriority());
    }
}

class EmailNotification extends Thread {
    public void run() {
        System.out.println("Email Notification running with priority: " + Thread.currentThread().getPriority());
    }
}

class InventoryUpdate extends Thread {
    public void run() {
        System.out.println("Inventory Update running with priority: " + Thread.currentThread().getPriority());
    }
}

public class Q_06 {
    public static void main(String[] args) {
        PaymentProcessing payment = new PaymentProcessing();
        EmailNotification email = new EmailNotification();
        InventoryUpdate inventory = new InventoryUpdate();

        payment.setPriority(Thread.MAX_PRIORITY);
        email.setPriority(Thread.NORM_PRIORITY);
        inventory.setPriority(Thread.MIN_PRIORITY);

        payment.start();
        email.start();
        inventory.start();
    }
}
