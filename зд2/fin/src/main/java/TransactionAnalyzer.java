import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/** Аналіз транзакцій: баланс, підрахунки, витрати, групування. */
public class TransactionAnalyzer {
    private final List<Transaction> transactions;
    private final DateTimeFormatter dateFormatter = Transaction.DATE_FORMAT;

    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = new ArrayList<>(transactions);
    }

    // Задача 2: загальний баланс
    public double calculateTotalBalance() {
        double balance = 0;
        for (Transaction t : transactions) balance += t.getAmount();
        return balance;
    }

    // Задача 3: кількість транзакцій за місяць у форматі "MM-yyyy"
    public int countTransactionsByMonth(String monthYear) {
        int count = 0;
        for (Transaction t : transactions) {
            LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
            if (date.format(DateTimeFormatter.ofPattern("MM-yyyy")).equals(monthYear)) count++;
        }
        return count;
    }

    // Задача 5: 10 найбільших витрат (Java Streams)
    public List<Transaction> findTopExpenses() {
        return findTopExpenses(10);
    }

    public List<Transaction> findTopExpenses(int limit) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)                        // лише витрати
                .sorted(Comparator.comparing(Transaction::getAmount))  // найбільші (найменші від'ємні) першими
                .limit(limit)
                .collect(Collectors.toList());
    }

    // ---------- Самостійна робота: найбільша / найменша витрата за період ----------

    private List<Transaction> expensesBetween(LocalDate from, LocalDate to) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate d = t.getLocalDate();
                    return !d.isBefore(from) && !d.isAfter(to);       // межі включно
                })
                .collect(Collectors.toList());
    }

    /** Найбільша витрата (за модулем суми) за період [from; to]. */
    public Optional<Transaction> findLargestExpense(LocalDate from, LocalDate to) {
        return expensesBetween(from, to).stream().min(Comparator.comparing(Transaction::getAmount));
    }

    /** Найменша витрата (за модулем суми) за період [from; to]. */
    public Optional<Transaction> findSmallestExpense(LocalDate from, LocalDate to) {
        return expensesBetween(from, to).stream().max(Comparator.comparing(Transaction::getAmount));
    }

    // ---------- Самостійна робота: суми витрат по категоріях і місяцях ----------

    /** Сумарні витрати (додатні числа) по категоріях, від найбільшої до найменшої. */
    public Map<String, Double> sumExpensesByCategory() {
        Map<String, Double> sums = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) sums.merge(t.getDescription(), -t.getAmount(), Double::sum);
        }
        Map<String, Double> sorted = new LinkedHashMap<>();
        sums.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> sorted.put(e.getKey(), e.getValue()));
        return sorted;
    }

    /** Сумарні витрати (додатні числа) по місяцях у хронологічному порядку. */
    public Map<YearMonth, Double> sumExpensesByMonth() {
        Map<YearMonth, Double> sums = new TreeMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) sums.merge(YearMonth.from(t.getLocalDate()), -t.getAmount(), Double::sum);
        }
        return sums;
    }

    // Задача 5 (етап 5): на що витрачено найбільше
    public Optional<Map.Entry<String, Double>> findTopSpendingCategory() {
        return sumExpensesByCategory().entrySet().stream().findFirst();
    }
}
