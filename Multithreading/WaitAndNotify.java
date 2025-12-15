package Multithreading;

public class WaitAndNotify {
    private static final Object LOCK = new Object();

    public static void main(String[] args) {
    	long curr = System.currentTimeMillis();
        Thread one = new Thread(() -> {
            try {
                one(curr);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread two = new Thread(() -> {
            try {
                two(curr);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        two.start();
        one.start();
    }

    private static void one(long curr) throws InterruptedException {
    	System.out.println("Inside one thread");
        synchronized (LOCK) {
        	Thread.sleep(500);
        	System.out.println(System.currentTimeMillis() - curr);
            System.out.println("Hello from method one...");
            LOCK.wait();
            Thread.sleep(500);
            System.out.println(System.currentTimeMillis() - curr);
            System.out.println("Back Again in the method one");
        }
    }

    private static void two(long curr) throws InterruptedException {
    	System.out.println("Inside two thread");
        synchronized (LOCK) {
        	Thread.sleep(500);
        	System.out.println(System.currentTimeMillis() - curr);
            System.out.println("Hello from method two...");
            LOCK.notify(); // Remaining code lines in the block are executed
            Thread.sleep(500);
            System.out.println(System.currentTimeMillis() - curr);
            System.out.println("Hello from method two even after notify...");
        }
    }
}