package dut.pd3.practics.practic2.financeanalyzer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class TransactionAnalyzerTest {

    @Test
    public void testCalculateTotalBalance() {
        // Створення тестових даних
        Transaction transaction1 = new Transaction("01-01-2023", 100.0, "Дохід");
        Transaction transaction2 = new Transaction("02-01-2023", -50.0, "Витрата");
        Transaction transaction3 = new Transaction("03-01-2023", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        // Виклик статичного методу, який потрібно протестувати
        double result = TransactionAnalyzer.calculateTotalBalance(transactions);

        // Перевірка результату
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    public void testCountTransactionsByMonth() {
        // Підготовка тестових даних
        Transaction transaction1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction transaction2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction transaction3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        // Перевірка результатів
        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    // ============ Самостійна робота: тест на 10 найбільших витрат ============

    @Test
    public void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();
        // 12 витрат: -100, -200, ..., -1200
        for (int i = 1; i <= 12; i++) {
            transactions.add(new Transaction(String.format("%02d-01-2024", i), -100.0 * i, "Витрата " + i));
        }
        // Дохід, який не повинен потрапити у витрати
        transactions.add(new Transaction("20-01-2024", 50000.0, "Зарплата"));

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(10, top.size(), "Має бути рівно 10 витрат");
        Assertions.assertEquals(-1200.0, top.get(0).getAmount(), "Першою має бути найбільша витрата");
        Assertions.assertEquals(-300.0, top.get(9).getAmount(), "Останньою має бути 10-та за величиною витрата");
        Assertions.assertTrue(top.stream().allMatch(t -> t.getAmount() < 0), "У списку мають бути лише витрати");
        for (int i = 1; i < top.size(); i++) {
            Assertions.assertTrue(top.get(i - 1).getAmount() <= top.get(i).getAmount(),
                    "Витрати мають бути відсортовані від найбільшої");
        }
    }

    @Test
    public void testFindTopExpensesWhenLessThanTen() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2024", -10.0, "A"),
                new Transaction("02-01-2024", 500.0, "Дохід"),
                new Transaction("03-01-2024", -30.0, "B"));

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(2, top.size());
        Assertions.assertEquals("B", top.get(0).getDescription());
    }

    // ========= Самостійна робота: найбільша і найменша витрати за період =========

    @Test
    public void testFindLargestAndSmallestExpenseInPeriod() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("30-11-2023", -9000.0, "Поза періодом"),
                new Transaction("05-12-2023", -1500.0, "Сільпо"),
                new Transaction("10-12-2023", 80000.0, "Зарплата"),
                new Transaction("15-12-2023", -3200.0, "Комунальні послуги"),
                new Transaction("31-12-2023", -250.0, "Кав'ярня"),
                new Transaction("01-01-2024", -10.0, "Поза періодом"));
        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);

        Optional<Transaction> largest = TransactionAnalyzer.findLargestExpense(transactions, from, to);
        Optional<Transaction> smallest = TransactionAnalyzer.findSmallestExpense(transactions, from, to);

        Assertions.assertTrue(largest.isPresent());
        Assertions.assertEquals("Комунальні послуги", largest.get().getDescription());
        Assertions.assertTrue(smallest.isPresent());
        Assertions.assertEquals("Кав'ярня", smallest.get().getDescription(), "Межа періоду включається");
    }

    @Test
    public void testFindExpenseInPeriodWithoutExpenses() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("10-12-2023", 80000.0, "Зарплата"));
        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);

        Assertions.assertTrue(TransactionAnalyzer.findLargestExpense(transactions, from, to).isEmpty());
        Assertions.assertTrue(TransactionAnalyzer.findSmallestExpense(transactions, from, to).isEmpty());
    }

    // ============ Самостійна робота: суми по категоріях та місяцях ============

    @Test
    public void testSumExpensesByCategory() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("05-12-2023", -1500.0, "Сільпо"),
                new Transaction("25-01-2024", -1500.0, "Сільпо"),
                new Transaction("12-01-2024", -1800.0, "Бензин"),
                new Transaction("10-12-2023", 80000.0, "Зарплата"));

        Map<String, Double> byCategory = TransactionAnalyzer.sumExpensesByCategory(transactions);

        Assertions.assertEquals(2, byCategory.size(), "Дохід не має потрапити у витрати");
        Assertions.assertEquals(3000.0, byCategory.get("Сільпо"));
        Assertions.assertEquals(1800.0, byCategory.get("Бензин"));
        Assertions.assertEquals("Сільпо", byCategory.keySet().iterator().next(), "Сортування за спаданням");
    }

    @Test
    public void testSumExpensesByMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("12-01-2024", -1800.0, "Бензин"),
                new Transaction("05-12-2023", -1500.0, "Сільпо"),
                new Transaction("15-12-2023", -3200.0, "Комунальні послуги"),
                new Transaction("02-01-2024", 85000.0, "Зарплата"));

        Map<YearMonth, Double> byMonth = TransactionAnalyzer.sumExpensesByMonth(transactions);

        Assertions.assertEquals(4700.0, byMonth.get(YearMonth.of(2023, 12)));
        Assertions.assertEquals(1800.0, byMonth.get(YearMonth.of(2024, 1)));
        Assertions.assertEquals(YearMonth.of(2023, 12), byMonth.keySet().iterator().next(), "Хронологічний порядок");
    }

    @Test
    public void testBuildBar() {
        Assertions.assertEquals("*****", TransactionReportGenerator.buildBar(4700.0));
        Assertions.assertEquals("*", TransactionReportGenerator.buildBar(250.0), "Мала витрата — хоча б одна *");
        Assertions.assertEquals("", TransactionReportGenerator.buildBar(0.0));
    }
}
