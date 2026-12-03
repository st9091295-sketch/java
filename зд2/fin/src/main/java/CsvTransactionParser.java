import java.util.ArrayList;
import java.util.List;

/** Парсер CSV: «Дата,Сума,Категорія». Пропускає заголовок, порожні та некоректні рядки. */
public class CsvTransactionParser implements TransactionParser {
    @Override
    public List<Transaction> parse(List<String> lines) {
        List<Transaction> result = new ArrayList<>();
        for (String raw : lines) {
            String line = raw.replace("\uFEFF", "").trim();   // прибираємо BOM і пробіли
            if (line.isEmpty()) continue;
            String[] values = line.split(",", 3);              // 3 частини: категорія може містити коми
            if (values.length < 3) continue;
            try {
                double amount = Double.parseDouble(values[1].trim());
                result.add(new Transaction(values[0].trim(), amount, values[2].trim()));
            } catch (NumberFormatException e) {
                // рядок-заголовок («Дата,Сума,Категорія») або сміття — пропускаємо
            }
        }
        return result;
    }
}
