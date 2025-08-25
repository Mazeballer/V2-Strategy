import java.util.List;

public interface SerializerStrategy {
    String serialize(List<Product> products);
    String defaultExtension();
}
