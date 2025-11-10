import java.util.Scanner;

public class Main {
    private static final double[] results = new double[100];
    private static int resultCount = 0;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("Введите операцию (+, -, *, /), 's' для истории или 'q' чтоб выйти");
            System.out.print("--> ");
            String operator = scan.nextLine();

            if (operator.equals("q")) break;

            if (operator.equals("s")) {
                System.out.println("\nИстория результатов:");
                if (resultCount == 0) {
                    System.out.println("История пуста");
                } else {
                    for (int i = 0; i < resultCount; i++) {
                        System.out.println((i + 1) + ": " + results[i]);
                    }
                }
                continue;
            }

            if (!operator.equals("+") && !operator.equals("-") &&
                    !operator.equals("*") && !operator.equals("/")) {
                System.out.println("не, не нашел такой опер");
                continue;
            }

            System.out.print("Введите первое число: ");
            double num1 = scan.nextDouble();
            System.out.print("Введите второе число: ");
            double num2 = scan.nextDouble();
            scan.nextLine(); // очистка буфера

            double currentResult = calc(operator, num1, num2);
            System.out.println("Результат: " + currentResult);

            if (resultCount < results.length) {
                results[resultCount] = currentResult;
                resultCount++;
            }
        }
    }

    private static double calc(String operator, double a, double b) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    System.out.println("Ошибка: деление на ноль!");
                    yield 0;
                }
                yield a / b;
            }

            default -> {
                System.out.println("Неверный оператор");
                yield 0;
            }
        };
    }
}