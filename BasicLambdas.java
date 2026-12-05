import java.util.List;
import java.util.function.Predicate;

public class BasicLambdas {
    public static void main(String[] args) {
        List<String> words = List.of("java", "", "lambda", "streams");

        // 1. Predicate to check if empty
        Predicate<String> isEmpty = s -> s == null || s.isEmpty();

        // 2. Filter and print in uppercase using consumer
        words.stream().filter(isEmpty.negate())
            .forEach(s -> System.out.println(s.toUpperCase()));
    }
}

