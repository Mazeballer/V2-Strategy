import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

public class DataExporterStrategy {
    private final InventoryRepository repo = new InventoryRepository();
    private SerializerStrategy strategy;

    public DataExporterStrategy(SerializerStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SerializerStrategy strategy) {
        this.strategy = strategy;
    }

    public void export() {
        //  Still non-portable for OS paths on purpose (Strategy focuses on format only)
        String root = "C:\\exports";
        String outFile = root + "\\inventory." + strategy.defaultExtension();

        List<Product> products = repo.getAll();
        String content = strategy.serialize(products);

        try {
            Files.createDirectories(Paths.get(root));
            Files.write(Paths.get(outFile), content.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Strategy export -> " + outFile);
        } catch (IOException e) {
            System.err.println("Export failed: " + e.getMessage());
        }
    }
}
