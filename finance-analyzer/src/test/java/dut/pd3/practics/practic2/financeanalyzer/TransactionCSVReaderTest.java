package dut.pd3.practics.practic2.financeanalyzer;

import dut.pd3.practics.practic2.financeanalyzer.source.DataSource;
import dut.pd3.practics.practic2.financeanalyzer.source.FileDataSource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/**
 * Самостійна робота: тести читання даних із CSV.
 */
class TransactionCSVReaderTest {

    @Test
    public void testParseLine() {
        Transaction t = TransactionCSVReader.parseLine("05-12-2023,-1500,Сільпо");

        Assertions.assertNotNull(t);
        Assertions.assertEquals("05-12-2023", t.getDate());
        Assertions.assertEquals(-1500.0, t.getAmount());
        Assertions.assertEquals("Сільпо", t.getDescription());
    }

    @Test
    public void testParseLineSkipsInvalidLines() {
        Assertions.assertNull(TransactionCSVReader.parseLine(""), "Порожній рядок");
        Assertions.assertNull(TransactionCSVReader.parseLine("date,amount,description"), "Заголовок");
        Assertions.assertNull(TransactionCSVReader.parseLine("05-12-2023,-1500"), "Не вистачає поля");
    }

    @Test
    public void testParseLines() {
        List<String> lines = Arrays.asList(
                "05-12-2023,-1500,Сільпо",
                "",
                "10-12-2023,80000,Зарплата");

        List<Transaction> transactions = TransactionCSVReader.parseLines(lines);

        Assertions.assertEquals(2, transactions.size());
        Assertions.assertEquals(new Transaction("10-12-2023", 80000.0, "Зарплата"), transactions.get(1));
    }

    @Test
    public void testReadTransactionsFromFile() throws URISyntaxException {
        Path path = Path.of(getClass().getResource("/test_transactions.csv").toURI());

        List<Transaction> transactions = TransactionCSVReader.readTransactions(new FileDataSource(path));

        Assertions.assertEquals(7, transactions.size(), "У тестовому файлі 7 транзакцій");
        Assertions.assertEquals(new Transaction("05-12-2023", -1500.0, "Сільпо"), transactions.get(0));
        Assertions.assertEquals(new Transaction("25-01-2024", -1500.0, "Сільпо"), transactions.get(6));
    }

    @Test
    public void testReadTransactionsByPath() throws URISyntaxException {
        String path = Path.of(getClass().getResource("/test_transactions.csv").toURI()).toString();

        List<Transaction> transactions = TransactionCSVReader.readTransactions(path);

        Assertions.assertEquals(7, transactions.size());
        Assertions.assertEquals(156750.0, TransactionAnalyzer.calculateTotalBalance(transactions));
    }

    @Test
    public void testReadTransactionsFromCustomSource() {
        // Задача 1.2*: будь-яке джерело даних — тут просто лямбда
        DataSource source = () -> List.of("01-01-2024,100,Дохід", "02-01-2024,-40,Кав'ярня");

        List<Transaction> transactions = TransactionCSVReader.readTransactions(source);

        Assertions.assertEquals(2, transactions.size());
        Assertions.assertEquals(60.0, TransactionAnalyzer.calculateTotalBalance(transactions));
    }

    @Test
    public void testReadTransactionsReturnsEmptyListOnError() {
        DataSource broken = () -> {
            throw new IOException("файл недоступний");
        };

        List<Transaction> transactions = TransactionCSVReader.readTransactions(broken);

        Assertions.assertTrue(transactions.isEmpty());
    }
}
