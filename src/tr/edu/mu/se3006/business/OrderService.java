package tr.edu.mu.se3006.business;
import tr.edu.mu.se3006.persistence.ProductRepository;

public class OrderService {
    // TODO: Define ProductRepository dependency
    public final ProductRepository repository;
    public OrderService(ProductRepository repository) { 
        this.repository = repository;
    }

    
    // TODO: Implement Constructor Injection
    
    public void placeOrder(Long productId, int quantity) {
        // TODO 1: Find product via repository
        var product = repository.findById(productId);
        // TODO 2: Check stock (throw IllegalArgumentException if insufficient)
        if (product== null || product.getStock() < quantity) {
            throw new IllegalArgumentException("Product not found");
        }
        // TODO 3: Reduce stock
        product.setStock(product.getStock() - quantity);

        // TODO 4: Save updated product
        repository.save(product);
    }
}
