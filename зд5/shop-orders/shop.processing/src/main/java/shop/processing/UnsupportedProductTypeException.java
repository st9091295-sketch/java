package shop.processing;

/**
 * Виключення, специфічне для узагальнень: у runtime тип товару не збігається з тим, для якого
 * створено обробник (наслідок стирання типів / raw-типів / небезпечних кастів).
 * Примітка: у Java сам клас-виключення не може бути параметризованим, тому типи зберігаємо як Class<?>.
 */
public class UnsupportedProductTypeException extends OrderProcessingException {
    private final Class<?> expected;
    private final Class<?> actual;

    public UnsupportedProductTypeException(Class<?> expected, Class<?> actual, Throwable cause) {
        super("Обробник очікує " + expected.getSimpleName() + ", а отримано " + actual.getSimpleName(), cause);
        this.expected = expected;
        this.actual = actual;
    }

    public UnsupportedProductTypeException(Class<?> expected, Class<?> actual) {
        this(expected, actual, null);
    }

    public Class<?> getExpected() { return expected; }
    public Class<?> getActual() { return actual; }
}
