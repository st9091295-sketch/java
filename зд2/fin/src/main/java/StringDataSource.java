import java.util.Arrays;
import java.util.List;

/** Джерело з готового тексту — зручне для юніт-тестів (без файлів і мережі). */
public class StringDataSource implements DataSource {
    private final String content;

    public StringDataSource(String content) { this.content = content; }

    @Override
    public List<String> readLines() {
        return Arrays.asList(content.split("\\R"));
    }
}
