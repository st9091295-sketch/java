import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Модель банківської транзакції. Поле description містить категорію (стовпець «Категорія» в CSV). */
public class Transaction {
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private String date;          // дата у форматі dd-MM-yyyy
    private double amount;        // сума (витрати від'ємні, доходи додатні)
    private String description;  // категорія / опис

    public Transaction(String date, double amount, String description) {
        this.date = date;
        this.amount = amount;
        this.description = description;
    }

    // Getters
    public String getDate() { return date; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }

    // Setters
    public void setDate(String date) { this.date = date; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDescription(String description) { this.description = description; }

    /** Дата як LocalDate (для порівнянь і групування). */
    public LocalDate getLocalDate() {
        return LocalDate.parse(date, DATE_FORMAT);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date='" + date + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                '}';
    }
}
