import java.util.Arrays;
import java.util.List;

public class SumWithReduce {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20);

        int sum = numbers.stream()
                .reduce(0, Integer::sum);   // القيمة الابتدائية 0 ثم جمع الأرقام

        System.out.println(sum);
    }
}
