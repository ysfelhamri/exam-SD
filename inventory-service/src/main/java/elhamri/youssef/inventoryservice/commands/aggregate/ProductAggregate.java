package elhamri.youssef.inventoryservice.commands.aggregate;

import elhamri.youssef.inventoryservice.commands.command.AddProductCommand;
import elhamri.youssef.inventoryservice.enums.ProductState;
import elhamri.youssef.inventoryservice.events.ProductCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class ProductAggregate {
    @AggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductState state;

    public ProductAggregate() {}

    public ProductAggregate(AddProductCommand command) {
        if(command.getPrice()<=0) throw new IllegalArgumentException("Price must be positive");
        if(command.getQuantity()<=0) throw new IllegalArgumentException("Quantity must be positive");
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                ProductState.Disponible

        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event){
        this.productId = event.getProductId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.state = event.getState();
    }
}
