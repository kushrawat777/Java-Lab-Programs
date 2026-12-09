public class Lab07_09_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(() -> {
            try {
                Thread.sleep(300);
                System.out.println("First task finished.");
            } catch (InterruptedException e) {
                System.out.println("First task interrupted.");
            }
        }, "SleepTask");

        Thread second = new Thread(() -> {
            System.out.println("Second task finished after join.");
        }, "JoinTask");

        Thread third = new Thread(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Third task finished.");
            } catch (InterruptedException e) {
                System.out.println("Third task was interrupted while sleeping.");
            }
        }, "InterruptTask");

        first.start();
        first.join();
        second.start();
        second.join();

        third.start();
        Thread.sleep(300);
        third.interrupt();
        third.join();
        System.out.println("All controlled thread operations completed.");
    }
}
