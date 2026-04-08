package tr.edu.mu.se3006;
import tr.edu.mu.se3006.presentation.OrderController;
import tr.edu.mu.se3006.business.OrderService;
import tr.edu.mu.se3006.persistence.ProductRepository;

public class Main {
    private static ProductRepository repository;
    private static OrderService service;
    private static OrderController controller;
    

    public static void main(String[] args) {
        System.out.println("🚀 System Starting...\n");
        
    repository = new ProductRepository();
    service = new OrderService(repository); 
    controller = new OrderController(service);   // TODO 1: Create the lowest layer (ProductRepository)
        
        // TODO 2: Create the middle layer (OrderService) and inject the repository
        
        // TODO 3: Create the top layer (OrderController) and inject the service
        
        System.out.println("--- Test Scenarios ---");
        controller.handleUserRequest(1L,2 );
        // TODO 4: Call handleUserRequest via the controller to test the system
        // e.g., controller.handleUserRequest(1L, 2);
    }
}
