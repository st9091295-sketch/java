import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

// Самостійна робота: тест читання даних із CSV
class TransactionCSVReaderTest {

    @Test
    public void shouldReadAllValidLinesAndSkipHeader() {
        String csv = "Дата,Сума,Категорія\n" +
                "05-12-2023,-450,Сільпо\n" +
                "10-12-2023,8000,Зарплата\n";
        List<Transaction> result = new TransactionCSVReader(new StringDataSource(csv)).readTransactions();

        Assertions.assertEquals(2, result.size(), "Заголовок має бути пропущений");
        Assertions.assertEquals("05-12-2023", result.get(0).getDate());
        Assertions.assertEquals(-450.0, result.get(0).getAmount(), 0.001);
        Assertions.assertEquals("Сільпо", result.get(0).getDescription());
        Assertions.assertEquals(8000.0, result.get(1).getAmount(), 0.001);
    }

    @Test
    public void shouldSkipBrokenAndEmptyLines() {
        String csv = "05-12-2023,-450,Сільпо\n\nабра-кадабра\n07-12-2023,не_число,Аптека\n";
        List<Transaction> result = new TransactionCSVReader(new StringDataSource(csv)).readTransactions();
        Assertions.assertEquals(1, result.size());
    }

    @Test
    public void shouldKeepCommasInsideDescription() {
        List<Transaction> result = new TransactionCSVReader(
                new StringDataSource("01-01-2024,-100,Кафе, десерт")).readTransactions();
        Assertions.assertEquals("Кафе, десерт", result.get(0).getDescription());
    }

    @Test
    public void shouldReturnEmptyListForMissingFile() {
        List<Transaction> result = new TransactionCSVReader(new FileDataSource("/no/such/file.csv")).readTransactions();
        Assertions.assertTrue(result.isEmpty());
    }
}
