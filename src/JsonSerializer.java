import java.util.List;
import java.util.stream.Collectors;

public class JsonSerializer {

    // Tiny hand-rolled JSON for the baseline (no libs)
    public String toJson(List<Product> products) {
        String items = products.stream().map(p ->
                String.format(
                        "{\"id\":\"%s\",\"name\":\"%s\",\"quantity\":%d,\"price\":%.2f}",
                        escape(p.getId()),
                        escape(p.getName()),
                        p.getQuantity(),
                        p.getPrice()
                )
        ).collect(Collectors.joining(","));
        return "[" + items + "]";
    }

    private String escape(String s) {
        return s.replace("\"", "\\\"");
    }
}
