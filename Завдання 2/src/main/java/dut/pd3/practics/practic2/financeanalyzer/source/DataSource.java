package dut.pd3.practics.practic2.financeanalyzer.source;

import java.io.IOException;
import java.util.List;

/**
 * Задача 1.2*: джерело даних, незалежне від формату та місця зберігання.
 * Воно лише повертає сирі рядки; їх обробкою (парсингом) займається
 * TransactionCSVReader. Нове джерело (БД, API, буфер обміну тощо)
 * додається реалізацією цього інтерфейсу без зміни логіки обробки.
 */
@FunctionalInterface
public interface DataSource {
    List<String> readLines() throws IOException;
}
