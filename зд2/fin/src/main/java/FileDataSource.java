import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/** Читає рядки з локального файлу. */
public class FileDataSource implements DataSource {
    private final String path;

    public FileDataSource(String path) { this.path = path; }

    @Override
    public List<String> readLines() throws IOException {
        return Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8);
    }
}
