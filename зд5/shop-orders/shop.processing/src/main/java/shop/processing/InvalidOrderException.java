package shop.processing;

/** Замовлення не пройшло бізнес-валідацію. */
public class InvalidOrderException extends OrderProcessingException {
    public InvalidOrderException(String message) { super(message); }
}
