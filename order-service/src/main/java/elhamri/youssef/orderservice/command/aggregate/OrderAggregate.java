package elhamri.youssef.orderservice.command.aggregate;

import elhamri.youssef.orderservice.command.command.AddCustomerCommand;
import elhamri.youssef.orderservice.command.command.AddOrderCommand;
import elhamri.youssef.orderservice.enums.OrderStatus;
import elhamri.youssef.orderservice.event.CustomerCreatedEvent;
import elhamri.youssef.orderservice.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;

@Aggregate
@Slf4j
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private Date createdAt;
    private Date deliveredAt;
    private String deliveryAddress;
    private OrderStatus status;
    private String customerId;

    public OrderAggregate() {
    }

    public OrderAggregate(AddOrderCommand command) {
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCreatedAt(),
                command.getDeliveredAt(),
                command.getDeliveryAddress(),
                command.getStatus(),
                command.getCustomerId()
        ));
    }
    @EventSourcingHandler
    public void on(OrderCreatedEvent event){
        this.customerId = event.getCustomerId();
        this.orderId = event.getOrderId();
        this.createdAt = event.getCreatedAt();
        this.deliveredAt = event.getDeliveredAt();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
    }
}
