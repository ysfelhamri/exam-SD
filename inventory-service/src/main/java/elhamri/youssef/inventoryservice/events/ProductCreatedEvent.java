package elhamri.youssef.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductCreatedEvent {
    private String productId;
    private String name;
    private Double price;
    private int quantity;
}
