public class Lab10_12_ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        Object lock = new Object();
        Thread worker = new Thread(() -> {
            System.out.println("Worker is running.");
            try {
                Thread.sleep(300);
                synchronized (lock) {
                    lock.wait();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "LifecycleWorker");

        System.out.println("NEW: " + worker.getState());
        worker.start();
        Thread.sleep(100);
        System.out.println("RUNNABLE/TIMED_WAITING: " + worker.getState());
        Thread.sleep(350);
        System.out.println("WAITING: " + worker.getState());

        synchronized (lock) {
            lock.notify();
        }
        worker.join();
        System.out.println("TERMINATED: " + worker.getState());

        Thread daemon = new Thread(() -> System.out.println("Daemon priority: " + Thread.currentThread().getPriority()));
        daemon.setDaemon(true);
        daemon.setPriority(Thread.MAX_PRIORITY);
        daemon.start();
        daemon.join();
    }
}
