package Parallel_Computing.Lab_03;

import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

class SharedList {
    private final ArrayList<Integer> list = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public void addElement(int value, String threadName) {
        lock.lock(); // acquire lock
        try {
            list.add(value);
            System.out.println(threadName + " added " + value);
        } finally {
            lock.unlock(); // release lock
        }
    }

    public ArrayList<Integer> getList() {
        return list;
    }
}

class MyThread extends Thread {
    private SharedList sharedList;

    public MyThread(SharedList sharedList, String name) {
        super(name);
        this.sharedList = sharedList;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            sharedList.addElement(i, getName());
            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }
}

public class Q_04 {
    public static void main(String[] args) throws InterruptedException {
        SharedList sharedList = new SharedList();

        Thread t1 = new MyThread(sharedList, "Thread-1");
        Thread t2 = new MyThread(sharedList, "Thread-2");
        Thread t3 = new MyThread(sharedList, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final ArrayList: " + sharedList.getList());
    }
}

