import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Шлях можна передати аргументом: URL або локальний файл (за замовчуванням — URL із завдання)
        String filePath = args.length > 0 ? args[0] : "https://informer.com.ua/dut/java/pr2.csv";

        TransactionCSVReader csvReader = TransactionCSVReader.forPath(filePath);
        List<Transaction> transactions = csvReader.readTransactions();

        if (transactions.isEmpty()) {
            System.out.println("Транзакцій не знайдено. Перевірте джерело даних: " + filePath);
            return;
        }

        // Задача 1: вивід вмісту
        System.out.println("Прочитано транзакцій: " + transactions.size());
        for (Transaction t : transactions) System.out.println(t);
        System.out.println();

        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);
        TransactionReportGenerator report = new TransactionReportGenerator();

        // Задачі 2–4
        report.printBalanceReport(analyzer.calculateTotalBalance());
        String monthYear = "01-2024";
        report.printTransactionsCountByMonth(monthYear, analyzer.countTransactionsByMonth(monthYear));

        // Задача 5
        report.printTopExpensesReport(analyzer.findTopExpenses());
        report.printTopCategory(analyzer.findTopSpendingCategory());

        // Самостійна робота
        LocalDate from = LocalDate.of(2023, 12, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);
        report.printLargestSmallestExpense(from + " — " + to,
                analyzer.findLargestExpense(from, to), analyzer.findSmallestExpense(from, to));
        report.printCategoryChart(analyzer.sumExpensesByCategory(), 1000);
        report.printMonthChart(analyzer.sumExpensesByMonth(), 1000);
    }
}
