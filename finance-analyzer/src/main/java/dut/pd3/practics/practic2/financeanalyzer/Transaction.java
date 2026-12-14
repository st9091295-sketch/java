package dut.pd3.practics.practic2.financeanalyzer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель банківської транзакції.
 * Lombok @Data генерує геттери, сеттери, equals/hashCode і toString,
 * @AllArgsConstructor — конструктор з усіма полями.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private String date;        // Дата у форматі dd-MM-yyyy
    private double amount;      // Сума: додатна — дохід, від'ємна — витрата
    private String description; // Опис / категорія
}
