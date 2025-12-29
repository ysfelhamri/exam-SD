package elhamri.youssef.inventoryservice.events;


import elhamri.youssef.inventoryservice.enums.ProductState;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductStateUpdatedEvent {
    private String productId;
    private ProductState state;
}
