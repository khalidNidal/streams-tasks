import java.util.Arrays;
import java.util.List;

public class NamesToUppercase {

    public static void main() {

        List<String> names = Arrays.asList("Laeth", "Ahmad", "Sara", "mohammed");
        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
