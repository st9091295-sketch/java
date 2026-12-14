package dut.pd3.practics.practic1.shop;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Товар: ID, назва, ціна, опис, категорія.
 * Lombok @Data замінює ручні геттери/сеттери (getId(), setPrice() тощо),
 * @AllArgsConstructor — конструктор з усіма полями.
 * toString() перевизначений вручну для виводу українською.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;             // Унікальний ідентифікатор товару
    private String name;        // Назва товару
    private double price;       // Ціна товару
    private String description; // Опис товару
    private Category category;  // Категорія товару

    @Override
    public String toString() {
        return "Товар{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                ", ціна=" + String.format("%.2f", price) +
                ", опис='" + description + '\'' +
                ", категорія='" + category.getName() + '\'' +
                '}';
    }
}
