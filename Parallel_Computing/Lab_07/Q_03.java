package Parallel_Computing.Lab_07;

class Simulation {
    static final int SIZE = 50;
    static int[][] image = new int[SIZE][SIZE];

    // Initialize the image
    static {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                image[i][j] = (i * j) % 20;
            }
        }
    }

    // Single-threaded brightness calculation
    public void singleThreaded() {
        long start = System.nanoTime();
        long total = 0;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                total += image[i][j];
            }
        }

        long end = System.nanoTime();
        System.out.println("Single-threaded total brightness: " + total);
        System.out.println("Execution time: " + (end - start) / 1_000_000.0 + " ms");
    }

    // Multi-threaded brightness calculation
    public void multiThreaded() {
        long start = System.nanoTime();

        class BrightnessTask extends Thread {
            int startRow, endRow;
            long partialSum = 0;

            BrightnessTask(int startRow, int endRow) {
                this.startRow = startRow;
                this.endRow = endRow;
            }

            public void run() {
                for (int i = startRow; i < endRow; i++) {
                    for (int j = 0; j < SIZE; j++) {
                        partialSum += image[i][j];
                    }
                }
            }
        }

        int mid = SIZE / 2;
        BrightnessTask t1 = new BrightnessTask(0, mid);
        BrightnessTask t2 = new BrightnessTask(mid, SIZE);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long total = t1.partialSum + t2.partialSum;
        long end = System.nanoTime();

        System.out.println("Multi-threaded total brightness: " + total);
        System.out.println("Execution time: " + (end - start) / 1_000_000.0 + " ms");
    }
}

public class Q_03 {
    public static void main(String[] args) {
        Simulation sim = new Simulation();

        System.out.println("Single-threaded computation:");
        sim.singleThreaded();

        System.out.println("\nMulti-threaded computation:");
        sim.multiThreaded();
    }
}
