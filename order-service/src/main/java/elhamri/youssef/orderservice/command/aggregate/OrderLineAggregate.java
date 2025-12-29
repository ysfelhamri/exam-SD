package elhamri.youssef.orderservice.command.aggregate;

import elhamri.youssef.orderservice.command.command.AddOrderCommand;
import elhamri.youssef.orderservice.command.command.AddOrderLineCommand;
import elhamri.youssef.orderservice.enums.OrderStatus;
import elhamri.youssef.orderservice.event.OrderCreatedEvent;
import elhamri.youssef.orderservice.event.OrderLineCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;

@Aggregate
@Slf4j
public class OrderLineAggregate {
    @AggregateIdentifier
    private String orderLineId;
    private int quantity;
    private double unitPrice;
    private double discount;
    private String orderId;
    private String productId;

    public OrderLineAggregate() {
    }

    public OrderLineAggregate(AddOrderLineCommand command) {
        AggregateLifecycle.apply(new OrderLineCreatedEvent(
                command.getId(),
                command.getQuantity(),
                command.getUnitPrice(),
                command.getDiscount(),
                command.getOrderId(),
                command.getProductId()

        ));
    }
    @EventSourcingHandler
    public void on(OrderLineCreatedEvent event){
        this.orderId = event.getOrderId();
        this.orderLineId = event.getOrderLineId();
        this.discount = event.getDiscount();
        this.quantity = event.getQuantity();
        this.unitPrice = event.getUnitPrice();
        this.productId = event.getProductId();
    }
}
