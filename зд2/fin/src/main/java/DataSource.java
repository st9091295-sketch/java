import java.io.IOException;
import java.util.List;

/** Джерело даних: повертає рядки тексту незалежно від того, звідки вони взяті. */
public interface DataSource {
    List<String> readLines() throws IOException;
}
