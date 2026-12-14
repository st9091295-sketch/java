package dut.pd3.practics.practic1.shop;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Категорія товару (наприклад, електроніка, одяг).
 * Lombok @Data генерує геттери, сеттери, equals/hashCode;
 * @AllArgsConstructor — конструктор Category(id, name).
 * toString() написаний вручну, тому Lombok його не генерує.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private int id;      // Унікальний ідентифікатор категорії
    private String name; // Назва категорії

    @Override
    public String toString() {
        return "Категорія{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                '}';
    }
}
