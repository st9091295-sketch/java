package shop.processing;

/** Базове перевірюване виключення обробки замовлення. */
public class OrderProcessingException extends Exception {
    public OrderProcessingException(String message) { super(message); }
    public OrderProcessingException(String message, Throwable cause) { super(message, cause); }
}
