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

    // Задача 2.2
    @Test
    public void testCalculateTotalBalance() {
        Transaction t1 = new Transaction("01-01-2023", 100.0, "Дохід");
        Transaction t2 = new Transaction("02-01-2023", -50.0, "Витрата");
        Transaction t3 = new Transaction("03-01-2023", 150.0, "Дохід");
        TransactionAnalyzer analyzer = new TransactionAnalyzer(Arrays.asList(t1, t2, t3));

        Assertions.assertEquals(200.0, analyzer.calculateTotalBalance(), 0.001,
                "Розрахунок загального балансу неправильний");
    }

    // Задача 3.2
    @Test
    public void testCountTransactionsByMonth() {
        Transaction t1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction t2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction t3 = new Transaction("05-03-2023", 100.0, "Дохід");
        TransactionAnalyzer analyzer = new TransactionAnalyzer(Arrays.asList(t1, t2, t3));

        Assertions.assertEquals(2, analyzer.countTransactionsByMonth("02-2023"), "Кількість за лютий неправильна");
        Assertions.assertEquals(1, analyzer.countTransactionsByMonth("03-2023"), "Кількість за березень неправильна");
        Assertions.assertEquals(0, analyzer.countTransactionsByMonth("04-2023"));
    }

    // Самостійна робота: тест на 10 найбільших витрат
    @Test
    public void testFindTopExpenses() {
        List<Transaction> list = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {                       // витрати -100, -200, ..., -1200
            list.add(new Transaction(String.format("%02d-03-2023", i), -100.0 * i, "Категорія" + i));
        }
        list.add(new Transaction("20-03-2023", 99999.0, "Зарплата"));   // дохід не має потрапити в топ

        List<Transaction> top = new TransactionAnalyzer(list).findTopExpenses();

        Assertions.assertEquals(10, top.size(), "Має бути рівно 10 витрат");
        Assertions.assertEquals(-1200.0, top.get(0).getAmount(), 0.001, "Першою має бути найбільша витрата");
        Assertions.assertEquals(-300.0, top.get(9).getAmount(), 0.001, "Десятою має бути -300");
        Assertions.assertTrue(top.stream().allMatch(t -> t.getAmount() < 0), "У топі лише витрати");
    }

    @Test
    public void testFindTopExpensesWhenFewerThanTen() {
        TransactionAnalyzer analyzer = new TransactionAnalyzer(Arrays.asList(
                new Transaction("01-01-2023", -10, "A"), new Transaction("02-01-2023", 500, "B")));
        Assertions.assertEquals(1, analyzer.findTopExpenses().size());
    }

    // Самостійна робота: найбільша / найменша витрата за період
    @Test
    public void testLargestAndSmallestExpenseInPeriod() {
        TransactionAnalyzer analyzer = new TransactionAnalyzer(Arrays.asList(
                new Transaction("05-12-2023", -450, "Сільпо"),
                new Transaction("07-12-2023", -120, "Аптека"),
                new Transaction("14-12-2023", -3200, "Оренда"),
                new Transaction("10-12-2023", 8000, "Зарплата"),
                new Transaction("05-01-2024", -9000, "Поза періодом")));

        LocalDate from = LocalDate.of(2023, 12, 1), to = LocalDate.of(2023, 12, 31);
        Optional<Transaction> largest = analyzer.findLargestExpense(from, to);
        Optional<Transaction> smallest = analyzer.findSmallestExpense(from, to);

        Assertions.assertEquals("Оренда", largest.get().getDescription());
        Assertions.assertEquals("Аптека", smallest.get().getDescription());
        Assertions.assertFalse(analyzer.findLargestExpense(LocalDate.of(2020, 1, 1), LocalDate.of(2020, 1, 31)).isPresent());
    }

    // Самостійна робота: суми по категоріях і місяцях
    @Test
    public void testSumExpensesByCategoryAndMonth() {
        TransactionAnalyzer analyzer = new TransactionAnalyzer(Arrays.asList(
                new Transaction("05-12-2023", -450, "Сільпо"),
                new Transaction("05-01-2024", -500, "Сільпо"),
                new Transaction("14-12-2023", -3200, "Оренда"),
                new Transaction("10-12-2023", 8000, "Зарплата")));

        Map<String, Double> byCat = analyzer.sumExpensesByCategory();
        Assertions.assertEquals(950.0, byCat.get("Сільпо"), 0.001);
        Assertions.assertEquals("Оренда", byCat.keySet().iterator().next(), "Першою має бути категорія з найбільшими витратами");
        Assertions.assertFalse(byCat.containsKey("Зарплата"), "Доходи не рахуються");

        Map<YearMonth, Double> byMonth = analyzer.sumExpensesByMonth();
        Assertions.assertEquals(3650.0, byMonth.get(YearMonth.of(2023, 12)), 0.001);
        Assertions.assertEquals(500.0, byMonth.get(YearMonth.of(2024, 1)), 0.001);
    }
}
