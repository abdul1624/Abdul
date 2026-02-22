

// Thread class
class MyThread extends Thread {

    public void run() {

        for (int i = 0; i < 5; i++) {

            System.out.println("Thread is running: Number " + i);

            try {
                // Pause the thread for 1 second
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted.");
            }
        }
    }
}

// Main class
public class SingleThreadExample {

    public static void main(String[] args) {

        // Create an instance of MyThread
        MyThread thread = new MyThread();

        // Start the thread
        thread.start();

        // Check if thread is alive
        System.out.println("Is the thread alive? " + thread.isAlive());

        // Wait for the thread to finish
        try {
            thread.join();   // main thread waits here
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }

        // After thread execution completes
        System.out.println("Thread has finished execution.");
    }
}