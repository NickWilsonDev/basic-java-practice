
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class CalculatorLambda {
    public static void main(String[] args) {
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;

        System.out.println("Sum: " + add.operate(10, 5));
        System.out.println("Product: " + multiply.operate(10, 5));
    }
}
