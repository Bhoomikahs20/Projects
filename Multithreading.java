public class MultiThreading{
    private int counter = 0;

    // Unsynchronized method (race condition risk)
    public void unsafeIncrement() {
        counter++; // PMD should flag this
    }

    // Improper locking (synchronized on this)
    public void badLocking() {
        synchronized (this) { // PMD should flag this as a potential issue
            System.out.println("Locked on 'this', which can cause deadlocks.");
        }
    }

    // Using Thread.run() instead of Thread.start()
    public void wrongThreadUsage() {
        Thread t = new Thread(() -> System.out.println("Running in a thread"));
        t.run(); // PMD should warn about this
    }
}
