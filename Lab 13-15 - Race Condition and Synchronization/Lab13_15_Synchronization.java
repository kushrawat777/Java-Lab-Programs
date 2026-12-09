public class Lab13_15_Synchronization {
    static class Counter {
        int value;

        void incrementUnsafe() {
            value++;
        }

        synchronized void incrementSafe() {
            value++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter unsafe = new Counter();
        Thread[] unsafeThreads = new Thread[8];
        for (int i = 0; i < unsafeThreads.length; i++) {
            unsafeThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    unsafe.incrementUnsafe();
                }
            });
            unsafeThreads[i].start();
        }
        for (Thread thread : unsafeThreads) {
            thread.join();
        }
        System.out.println("Unsafe counter: " + unsafe.value + " (expected 8000)");

        Counter safe = new Counter();
        Thread[] safeThreads = new Thread[8];
        for (int i = 0; i < safeThreads.length; i++) {
            safeThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    safe.incrementSafe();
                }
            });
            safeThreads[i].start();
        }
        for (Thread thread : safeThreads) {
            thread.join();
        }
        System.out.println("Synchronized counter: " + safe.value + " (expected 8000)");
    }
}
