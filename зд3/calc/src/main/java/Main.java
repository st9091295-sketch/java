import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    /** Перетворює рядок на число; приймає і крапку, і кому як роздільник. */
    static double parseNumber(String text) throws InvalidInputException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException("Порожнє значення — введіть число");
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + text.trim() + "' не є числом");
        }
    }

    /** Виконує операцію над введеними рядками (винесено окремо, щоб було зручно тестувати). */
    static double calculate(String first, String second, String operation) throws InvalidInputException {
        Calculator calc = new Calculator();
        String op = operation == null ? "" : operation.trim().toLowerCase();

        double a = parseNumber(first);
        if (op.equals("sqrt")) {              // корінь використовує лише перше число
            return calc.sqrt(a);
        }
        double b = parseNumber(second);
        switch (op) {
            case "+": return calc.add(a, b);
            case "-": return calc.subtract(a, b);
            case "*": return calc.multiply(a, b);
            case "/": return calc.divide(a, b);
            default:
                throw new InvalidInputException("Невідома операція '" + operation + "'. Доступні: + - * / sqrt");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Калькулятор === (для виходу введіть q замість першого числа)");

        while (true) {
            try {
                System.out.print("\nПерше число: ");
                String first = scanner.nextLine();
                if (first.trim().equalsIgnoreCase("q")) {
                    System.out.println("До побачення!");
                    break;
                }
                System.out.print("Друге число (для sqrt — будь-що): ");
                String second = scanner.nextLine();
                System.out.print("Операція (+, -, *, /, sqrt): ");
                String operation = scanner.nextLine();

                double result = calculate(first, second, operation);
                System.out.println("Результат: " + result);

            } catch (InvalidInputException e) {
                System.out.println("Помилка введення: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("Математична помилка: " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("\nВвід завершено.");
                break;
            } finally {
                System.out.println("Обробку запиту завершено.");
            }
        }
    }
}
