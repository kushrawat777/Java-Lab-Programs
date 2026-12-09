import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Lab50_51_LambdaExpressions {
    static class Employee {
        int id;
        String name;
        double salary;

        Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public String toString() {
            return id + " " + name + " " + salary;
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(3, "Neha", 55000));
        employees.add(new Employee(1, "Asha", 72000));
        employees.add(new Employee(2, "Ravi", 48000));

        employees.sort(new Comparator<Employee>() {
            public int compare(Employee first, Employee second) {
                return Double.compare(first.salary, second.salary);
            }
        });
        System.out.println("Anonymous Comparator: " + employees);

        employees.sort((first, second) -> Integer.compare(first.id, second.id));
        System.out.println("Lambda Comparator: " + employees);

        Predicate<Employee> highSalary = employee -> employee.salary >= 50000;
        System.out.print("High salary: ");
        employees.stream().filter(highSalary).forEach(System.out::println);

        Function<Employee, String> nameOnly =
                employee -> employee.name.toUpperCase();
        System.out.println("Names: " + employees.stream().map(nameOnly).toList());

        Consumer<Employee> display = employee -> System.out.println("Employee: " + employee);
        employees.forEach(display);

        Supplier<Employee> generated =
                () -> new Employee(4, "Generated", 60000);
        System.out.println("Supplier: " + generated.get());

        Runnable methodReferenceRunnable = employees::clear;
        methodReferenceRunnable.run();
        System.out.println("Cleared by method reference: " + employees);
    }
}
