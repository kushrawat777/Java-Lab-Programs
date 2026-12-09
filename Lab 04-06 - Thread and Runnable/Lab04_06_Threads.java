public class Lab04_06_Threads {
    static class TaskThread extends Thread {
        TaskThread(String name) {
            super(name);
        }

        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " executing " + i);
            }
        }
    }

    static class TaskRunnable implements Runnable {
        public void run() {
            Thread thread = Thread.currentThread();
            for (int i = 1; i <= 5; i++) {
                System.out.println(thread.getName() + " executing " + i);
            }
        }
    }

    public static void main(String[] args) {
        Thread first = new TaskThread("Thread-Task");
        Thread second = new Thread(new TaskRunnable(), "Runnable-Task");
        first.start();
        second.start();
    }
}
