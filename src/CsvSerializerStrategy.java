import java.util.List;

public class CsvSerializerStrategy implements SerializerStrategy {

    @Override
    public String serialize(List<Product> products) {
        StringBuilder sb = new StringBuilder("id,name,quantity,price\n");
        for (Product p : products) {
            sb.append(safe(p.getId())).append(",")
                    .append(safe(p.getName())).append(",")
                    .append(p.getQuantity()).append(",")
                    .append(String.format(java.util.Locale.US, "%.2f", p.getPrice()))
                    .append("\n");
        }
        return sb.toString();
    }

    @Override
    public String defaultExtension() {
        return "csv";
    }

    private String safe(String s) {
        if (s == null) return "";
        // very simple CSV safety for baseline: replace commas and quotes
        return s.replace(",", " ").replace("\"", "'");
    }
}
