import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/** Виведення звітів. Уся логіка друку зосереджена тут. */
public class TransactionReportGenerator {

    public void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public void printTopCategory(Optional<Map.Entry<String, Double>> top) {
        if (top.isPresent()) {
            System.out.println(String.format(Locale.US, "Найбільше витрачено на: %s (%.2f)",
                    top.get().getKey(), top.get().getValue()));
        } else {
            System.out.println("Витрат немає.");
        }
    }

    public void printLargestSmallestExpense(String periodLabel, Optional<Transaction> largest, Optional<Transaction> smallest) {
        System.out.println("Витрати за період " + periodLabel + ":");
        System.out.println("  Найбільша:  " + (largest.isPresent() ? format(largest.get()) : "немає витрат"));
        System.out.println("  Найменша:   " + (smallest.isPresent() ? format(smallest.get()) : "немає витрат"));
    }

    private String format(Transaction t) {
        return t.getDescription() + ", " + t.getDate() + ", " + t.getAmount();
    }

    /** Текстова гістограма витрат по категоріях: один '*' = unit грн. */
    public void printCategoryChart(Map<String, Double> byCategory, double unit) {
        System.out.println("\nВитрати по категоріях (1 * = " + (long) unit + " грн):");
        for (Map.Entry<String, Double> e : byCategory.entrySet()) {
            printBar(e.getKey(), e.getValue(), unit);
        }
    }

    /** Текстова гістограма витрат по місяцях: один '*' = unit грн. */
    public void printMonthChart(Map<YearMonth, Double> byMonth, double unit) {
        System.out.println("\nВитрати по місяцях (1 * = " + (long) unit + " грн):");
        DateTimeFormatter f = DateTimeFormatter.ofPattern("MM-yyyy");
        for (Map.Entry<YearMonth, Double> e : byMonth.entrySet()) {
            printBar(e.getKey().format(f), e.getValue(), unit);
        }
    }

    private void printBar(String label, double amount, double unit) {
        int stars = (int) Math.round(amount / unit);
        if (stars == 0 && amount > 0) stars = 1;      // навіть мала сума має хоча б один символ
        System.out.println(String.format(Locale.US, "%-22s %10.2f | %s", label, amount, "*".repeat(stars)));
    }
}
