import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lab22_24_ExecutorService {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) {
            int taskNumber = i;
            pool.submit(() -> System.out.println(
                    "Task " + taskNumber + " on " + Thread.currentThread().getName()));
        }
        pool.shutdown();
        if (pool.awaitTermination(5, TimeUnit.SECONDS)) {
            System.out.println("Executor terminated successfully.");
        } else {
            System.out.println("Executor did not terminate in time.");
        }
    }
}
