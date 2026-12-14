package dut.pd3.practics.practic2.financeanalyzer;

import java.time.LocalDate;
import java.util.List;

/**
 * Головний клас: лише ініціалізує дані та запускає аналіз і звітування.
 * Шлях до CSV можна передати аргументом (URL або локальний файл).
 */
public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "https://informer.com.ua/dut/java/pr2.csv";

        // Задача 1. Читання файлу
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
        if (transactions.isEmpty()) {
            System.out.println("Не вдалося прочитати транзакції з " + filePath);
            return;
        }
        System.out.println("Прочитано транзакцій: " + transactions.size());
        transactions.forEach(System.out::println);
        System.out.println();

        // Задача 2. Загальний баланс
        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        // Задача 3. Кількість транзакцій за місяць
        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);
        System.out.println();

        // Задача 5. 10 найбільших витрат
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);
        System.out.println();

        // Самостійна робота: найбільша і найменша витрати за період
        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);
        TransactionReportGenerator.printMinMaxExpenses(from, to,
                TransactionAnalyzer.findLargestExpense(transactions, from, to),
                TransactionAnalyzer.findSmallestExpense(transactions, from, to));
        System.out.println();

        // Самостійна робота: текстові діаграми витрат
        TransactionReportGenerator.printExpensesByCategoryChart(
                TransactionAnalyzer.sumExpensesByCategory(transactions));
        System.out.println();
        TransactionReportGenerator.printExpensesByMonthChart(
                TransactionAnalyzer.sumExpensesByMonth(transactions));
    }
}
