import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Читає транзакції: джерело (DataSource) і формат (TransactionParser) підключаються ззовні,
 * тому можна змінити URL на файл або CSV на інший формат без зміни логіки аналізу.
 */
public class TransactionCSVReader {
    private final DataSource source;
    private final TransactionParser parser;

    public TransactionCSVReader(DataSource source, TransactionParser parser) {
        this.source = source;
        this.parser = parser;
    }

    /** Зручний конструктор: CSV-парсер за замовчуванням. */
    public TransactionCSVReader(DataSource source) {
        this(source, new CsvTransactionParser());
    }

    public List<Transaction> readTransactions() {
        try {
            return parser.parse(source.readLines());
        } catch (IOException e) {
            System.err.println("Помилка читання даних: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /** Фабрика: для шляху, що починається з http — URL, інакше — локальний файл. */
    public static TransactionCSVReader forPath(String path) {
        DataSource ds = path.startsWith("http") ? new UrlDataSource(path) : new FileDataSource(path);
        return new TransactionCSVReader(ds);
    }
}
