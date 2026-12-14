package dut.pd3.practics.practic2.financeanalyzer;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Виведення звітів про транзакції в консоль.
 *
 * Абстрактний клас зі статичними методами: генератор звітів не має стану,
 * тому окремий екземпляр не потрібен.
 */
public abstract class TransactionReportGenerator {

    /** Скільки гривень відповідає одному символу '*' у текстовій діаграмі. */
    public static final double UAH_PER_STAR = 1000;

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        int i = 1;
        for (Transaction expense : topExpenses) {
            System.out.printf("%2d. %s  %-22s %10.2f%n", i++, expense.getDate(),
                    expense.getDescription(), expense.getAmount());
        }
    }

    // ===================== Самостійна робота =====================

    public static void printMinMaxExpenses(LocalDate from, LocalDate to,
                                           Optional<Transaction> largest, Optional<Transaction> smallest) {
        System.out.println("Витрати за період " + from.format(TransactionAnalyzer.DATE_FORMATTER)
                + " — " + to.format(TransactionAnalyzer.DATE_FORMATTER) + ":");
        if (largest.isEmpty()) {
            System.out.println("  витрат за цей період немає");
            return;
        }
        System.out.println("  найбільша: " + format(largest.get()));
        System.out.println("  найменша:  " + format(smallest.get()));
    }

    /** Текстова діаграма сумарних витрат по категоріях. */
    public static void printExpensesByCategoryChart(Map<String, Double> byCategory) {
        System.out.println("Витрати по категоріях (1 * = " + (int) UAH_PER_STAR + " грн):");
        byCategory.forEach((category, sum) -> printBar(category, sum));
    }

    /** Текстова діаграма сумарних витрат по місяцях. */
    public static void printExpensesByMonthChart(Map<YearMonth, Double> byMonth) {
        System.out.println("Витрати по місяцях (1 * = " + (int) UAH_PER_STAR + " грн):");
        byMonth.forEach((month, sum) -> printBar(month.format(TransactionAnalyzer.MONTH_FORMATTER), sum));
    }

    /**
     * Кількість символів '*' для суми: округлення до найближчої тисячі,
     * але хоча б одна зірочка для будь-якої ненульової суми, щоб дрібні витрати було видно.
     */
    public static String buildBar(double sum) {
        int stars = (int) Math.round(sum / UAH_PER_STAR);
        if (stars == 0 && sum > 0) {
            stars = 1;
        }
        return "*".repeat(stars);
    }

    private static void printBar(String label, double sum) {
        System.out.printf("  %-22s | %-40s %10.2f грн%n", label, buildBar(sum), sum);
    }

    private static String format(Transaction t) {
        return t.getDate() + ", " + t.getDescription() + ", " + String.format("%.2f", t.getAmount());
    }
}
