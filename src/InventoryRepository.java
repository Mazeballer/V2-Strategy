import java.util.ArrayList;
import java.util.List;

public class InventoryRepository {

    // Simulated in-memory data
    public List<Product> getAll() {
        List<Product> items = new ArrayList<>();
        items.add(new Product("P-1001", "Ball", 30, 9.90));
        items.add(new Product("P-1002", "Racket", 12, 129.00));
        items.add(new Product("P-1003", "Shoes", 8, 249.50));
        return items;
    }
}
