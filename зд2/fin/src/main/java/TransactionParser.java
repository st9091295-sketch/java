import java.util.List;

/** Перетворює рядки певного формату (CSV, JSON, ...) у список транзакцій. */
public interface TransactionParser {
    List<Transaction> parse(List<String> lines);
}
