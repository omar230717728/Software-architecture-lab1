package tr.edu.mu.se3006.presentation;
import tr.edu.mu.se3006.business.OrderService;
import tr.edu.mu.se3006.domain.Order;

public class OrderController {
    // TODO: Define OrderService dependency and use Constructor Injection
    public final OrderService service;
    public OrderController(OrderService service) {
        this.service = service;
    }
    

    public void handleUserRequest(Long productId, int quantity) {
        System.out.println(">>> New Request: Product ID=" + productId + ", Quantity=" + quantity);
        // TODO: Call placeOrder inside a try-catch block. 
        try{
            service.placeOrder(productId, quantity);
            System.out.println("✅ Order Confirmed");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
        // Print "✅ Order Confirmed" on success, or "❌ ERROR: [message]" on failure.
    }
}
