import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Lab56_57_Collectors {
    static class Student {
        String name;
        String department;
        double marks;

        Student(String name, String department, double marks) {
            this.name = name;
            this.department = department;
            this.marks = marks;
        }

        public String toString() {
            return name + "(" + marks + ")";
        }
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Asha", "CSE", 88),
                new Student("Ravi", "ECE", 42),
                new Student("Neha", "CSE", 76),
                new Student("Isha", "ECE", 55));

        List<Student> studentList = students.stream().collect(Collectors.toList());
        Set<Student> studentSet = students.stream().collect(Collectors.toSet());
        System.out.println("toList: " + studentList);
        System.out.println("toSet: " + studentSet);
        System.out.println("joining names: " +
                students.stream().map(s -> s.name).collect(Collectors.joining(", ")));

        Map<String, List<Student>> grouped =
                students.stream().collect(Collectors.groupingBy(s -> s.department));
        System.out.println("groupingBy department: " + grouped);

        Map<Boolean, List<Student>> partitions =
                students.stream().collect(Collectors.partitioningBy(s -> s.marks >= 50));
        System.out.println("Passing: " + partitions.get(true));
        System.out.println("Failing: " + partitions.get(false));

        long count = students.stream().collect(Collectors.counting());
        DoubleSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingDouble(s -> s.marks));
        System.out.println("Count: " + count);
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}
