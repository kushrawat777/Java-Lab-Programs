import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Lab52_55_StreamAPI {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 10, 3, 8, 7, 1);

        System.out.println("filter even: " + numbers.stream()
                .filter(n -> n % 2 == 0).toList());
        System.out.println("map square: " + numbers.stream()
                .map(n -> n * n).toList());
        System.out.println("sorted: " + numbers.stream()
                .sorted().toList());
        System.out.println("distinct: " + numbers.stream()
                .distinct().toList());
        System.out.println("limit 4: " + numbers.stream()
                .limit(4).toList());
        System.out.println("skip 3: " + numbers.stream()
                .skip(3).toList());
        System.out.println("count: " + numbers.stream().count());
        System.out.println("min: " + numbers.stream().min(Integer::compareTo).orElse(null));
        System.out.println("max: " + numbers.stream().max(Integer::compareTo).orElse(null));
        System.out.println("findFirst: " + numbers.stream().findFirst().orElse(null));
        System.out.println("anyMatch greater than 9: " +
                numbers.stream().anyMatch(n -> n > 9));
        System.out.println("reduce sum: " +
                numbers.stream().reduce(0, Integer::sum));

        int conventionalSum = 0;
        for (int number : numbers) {
            conventionalSum += number;
        }
        System.out.println("Conventional sum loop: " + conventionalSum);

        Optional<Integer> firstEven = numbers.stream().filter(n -> n % 2 == 0).findFirst();
        System.out.println("First even: " + firstEven.orElse(null));
    }
}
