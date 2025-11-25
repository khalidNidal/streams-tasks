import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentOperations {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Laeth",   85, 'A'),
                new Student("Ahmad",   72, 'B'),
                new Student("Sara",    68, 'C'),
                new Student("Omar",    90, 'A'),
                new Student("Hala",    74, 'B'),
                new Student("Yousef",  59, 'D')
        );

        students.stream()
                .filter(s -> s.getScore() > 70)
                .map(Student::getName)
                .sorted(Comparator.naturalOrder())
                .forEach(System.out::println);



        Map<Character, Long> countByGrade = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getGrade,
                        Collectors.counting()
                ));

        countByGrade.forEach((grade, count) ->
                System.out.println("grade " + grade + " -> " + count + " student(s)")
        );
    }
}
