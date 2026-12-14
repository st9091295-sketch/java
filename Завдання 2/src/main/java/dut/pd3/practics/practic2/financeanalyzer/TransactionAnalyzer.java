package dut.pd3.practics.practic2.financeanalyzer;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Аналіз списку транзакцій.
 *
 * Абстрактний клас зі статичними методами: аналізатор не потребує
 * власного стану — список транзакцій передається параметром,
 * тому окремий екземпляр об'єкта не створюється.
 */
public abstract class TransactionAnalyzer {

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("MM-yyyy");

    /** Задача 2. Загальний баланс усіх транзакцій. */
    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    /** Задача 3. Кількість транзакцій за місяць у форматі "MM-yyyy". */
    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            String transactionMonthYear = parseDate(transaction).format(MONTH_FORMATTER);
            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    /** Задача 5. 10 найбільших витрат (від найбільшої до меншої). */
    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return findTopExpenses(transactions, 10);
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions, int limit) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)                       // лише витрати
                .sorted(Comparator.comparingDouble(Transaction::getAmount)) // -5000 раніше за -100
                .limit(limit)
                .collect(Collectors.toList());
    }

    // ===================== Самостійна робота =====================

    /** Витрати за період [from; to] включно. */
    public static List<Transaction> findExpensesInPeriod(List<Transaction> transactions,
                                                         LocalDate from, LocalDate to) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate d = parseDate(t);
                    return !d.isBefore(from) && !d.isAfter(to);
                })
                .collect(Collectors.toList());
    }

    /** Найбільша витрата (максимальна сума за модулем) за період. */
    public static Optional<Transaction> findLargestExpense(List<Transaction> transactions,
                                                           LocalDate from, LocalDate to) {
        return findExpensesInPeriod(transactions, from, to).stream()
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    /** Найменша витрата (мінімальна сума за модулем) за період. */
    public static Optional<Transaction> findSmallestExpense(List<Transaction> transactions,
                                                            LocalDate from, LocalDate to) {
        return findExpensesInPeriod(transactions, from, to).stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    /**
     * Сумарні витрати по категоріях (опис транзакції), додатним числом.
     * Відсортовано за спаданням суми.
     */
    public static Map<String, Double> sumExpensesByCategory(List<Transaction> transactions) {
        Map<String, Double> sums = transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(Transaction::getDescription,
                        Collectors.summingDouble(t -> -t.getAmount())));
        return sums.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, java.util.LinkedHashMap::new));
    }

    /** Сумарні витрати по місяцях (у хронологічному порядку), додатним числом. */
    public static Map<YearMonth, Double> sumExpensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(t -> YearMonth.from(parseDate(t)),
                        TreeMap::new,
                        Collectors.summingDouble(t -> -t.getAmount())));
    }

    /** Перетворення рядкової дати транзакції у LocalDate. */
    public static LocalDate parseDate(Transaction transaction) {
        return LocalDate.parse(transaction.getDate(), DATE_FORMATTER);
    }
}
