package elhamri.youssef.inventoryservice.events;

import elhamri.youssef.inventoryservice.enums.ProductState;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductCreatedEvent {
    private String productId;
    private String name;
    private Double price;
    private int quantity;
    private ProductState state;
}
