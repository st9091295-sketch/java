/** Власне виключення для некоректних вхідних даних (не число, NaN/нескінченність, від'ємне під коренем тощо). */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
