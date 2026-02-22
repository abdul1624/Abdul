Exp : 14(multiple thread)

class MyThread extends Thread {

    private String threadName;

    // Constructor to set the thread name
    public MyThread(String name) {
        this.threadName = name;
    }

    // run() method
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(threadName + " is running: Number " + i);
            try {
                // Pause thread for 1 second
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(threadName + " was interrupted.");
            }
        }
    }
}

public class MultipleThreadsExample {

    public static void main(String[] args) {

        // Create multiple thread instances
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");
        MyThread thread3 = new MyThread("Thread-3");

        // Start the threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Check if threads are alive
        System.out.println("Is Thread-1 alive? " + thread1.isAlive());
        System.out.println("Is Thread-2 alive? " + thread2.isAlive());
        System.out.println("Is Thread-3 alive? " + thread3.isAlive());

        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }

        // Message after completion
        System.out.println("All threads have finished execution.");
    }
}