public class Lab16_18_SynchronizedBlock {
    static class SharedTasks {
        int taskA;
        int taskB;

        void runA() {
            synchronized (this) {
                taskA++;
            }
        }

        synchronized void runB() {
            taskB++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SharedTasks shared = new SharedTasks();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < threads.length; i++) {
            boolean useA = i % 2 == 0;
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    if (useA) {
                        shared.runA();
                    } else {
                        shared.runB();
                    }
                }
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Synchronized block task A: " + shared.taskA);
        System.out.println("Synchronized method task B: " + shared.taskB);
    }
}
