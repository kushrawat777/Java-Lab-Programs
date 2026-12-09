import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Lab25_27_CallableFuture {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        Callable<Integer> factorial = () -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) {
                result *= i;
            }
            return result;
        };
        Callable<Integer> square = () -> 9 * 9;
        Callable<Integer> sum = () -> {
            int total = 0;
            for (int i = 1; i <= 10; i++) {
                total += i;
            }
            return total;
        };

        Future<Integer> factorialFuture = pool.submit(factorial);
        Future<Integer> squareFuture = pool.submit(square);
        Future<Integer> sumFuture = pool.submit(sum);
        System.out.println("Factorial of 5: " + factorialFuture.get());
        System.out.println("Square of 9: " + squareFuture.get());
        System.out.println("Sum 1 to 10: " + sumFuture.get());
        pool.shutdown();

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.schedule(() -> System.out.println("Delayed scheduled task executed."),
                500, TimeUnit.MILLISECONDS);
        scheduler.shutdown();
        scheduler.awaitTermination(2, TimeUnit.SECONDS);
    }
}
