package dut.pd3.practics.practic2.financeanalyzer;

import dut.pd3.practics.practic2.financeanalyzer.source.DataSource;
import dut.pd3.practics.practic2.financeanalyzer.source.FileDataSource;
import dut.pd3.practics.practic2.financeanalyzer.source.UrlDataSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Читає транзакції з CSV і перетворює їх у об'єкти Transaction.
 *
 * Клас не має стану, тому зроблений абстрактним зі статичними методами:
 * створювати його екземпляр немає потреби (і неможливо).
 * Виклик: TransactionCSVReader.readTransactions(path).
 */
public abstract class TransactionCSVReader {

    private static final String SEPARATOR = ",";

    /**
     * Читає транзакції з URL (http/https) або з локального файлу —
     * джерело обирається автоматично за шляхом.
     */
    public static List<Transaction> readTransactions(String filePath) {
        return readTransactions(createSource(filePath));
    }

    /**
     * Читає транзакції з будь-якого джерела даних (Задача 1.2*).
     */
    public static List<Transaction> readTransactions(DataSource source) {
        try {
            return parseLines(source.readLines());
        } catch (IOException e) {
            System.err.println("Помилка читання даних: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Обробка даних: перетворення сирих рядків CSV у список транзакцій.
     * Порожні та некоректні рядки пропускаються.
     */
    public static List<Transaction> parseLines(List<String> lines) {
        List<Transaction> transactions = new ArrayList<>();
        for (String line : lines) {
            Transaction transaction = parseLine(line);
            if (transaction != null) {
                transactions.add(transaction);
            }
        }
        return transactions;
    }

    /**
     * Перетворює один рядок "dd-MM-yyyy,сума,опис" у Transaction.
     * Повертає null, якщо рядок порожній або має неправильний формат.
     */
    public static Transaction parseLine(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }
        // limit 3 — щоб кома в описі не розбивала його на частини
        String[] values = line.replace("﻿", "").split(SEPARATOR, 3);
        if (values.length < 3) {
            return null;
        }
        try {
            return new Transaction(values[0].trim(), Double.parseDouble(values[1].trim()), values[2].trim());
        } catch (NumberFormatException e) {
            return null; // наприклад, рядок-заголовок
        }
    }

    private static DataSource createSource(String filePath) {
        String lower = filePath.toLowerCase();
        if (lower.startsWith("http://") || lower.startsWith("https://")) {
            return new UrlDataSource(filePath);
        }
        return new FileDataSource(Path.of(filePath));
    }
}
