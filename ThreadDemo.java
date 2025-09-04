class SharedResource {
    private int count = 0;

    // synchronized method ensures thread safety
    public synchronized void increment(String threadName) {
        count++;
        System.out.println(threadName + " incremented count to: " + count);
    }

    public int getCount() {
        return count;
    }
}

// Thread using Runnable interface
class MyRunnable implements Runnable {
    SharedResource resource;

    MyRunnable(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        String tName = Thread.currentThread().getName();
        for (int i = 1; i <= 3; i++) {
            resource.increment(tName);
            try {
                Thread.sleep(500); // simulate work
            } catch (InterruptedException e) {
                System.out.println(tName + " interrupted!");
            }
        }
    }
}

// Thread using Thread class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " working: " + i);
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted!");
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        // Shared resource
        SharedResource resource = new SharedResource();

        // Creating threads using Runnable
        Thread t1 = new Thread(new MyRunnable(resource), "Worker-1");
        Thread t2 = new Thread(new MyRunnable(resource), "Worker-2");

        // Creating thread using Thread class
        MyThread t3 = new MyThread();
        t3.setName("Extended-Thread");

        // Setting priorities
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        // Starting threads
        System.out.println("Starting threads...");
        t1.start();
        t2.start();
        t3.start();

        // Check if alive
        System.out.println("t1 alive? " + t1.isAlive());

        // Wait for threads to finish
        t1.join();
        t2.join();
        t3.join();

        // Final check
        System.out.println("All threads finished!");
        System.out.println("Final count from shared resource: " + resource.getCount());
    }
}
