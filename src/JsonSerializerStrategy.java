import java.util.List;

// Reuse your existing baseline JsonSerializer under the hood
public class JsonSerializerStrategy implements SerializerStrategy {
    private final JsonSerializer json = new JsonSerializer();

    @Override
    public String serialize(List<Product> products) {
        return json.toJson(products);
    }

    @Override
    public String defaultExtension() {
        return "json";
    }
}
