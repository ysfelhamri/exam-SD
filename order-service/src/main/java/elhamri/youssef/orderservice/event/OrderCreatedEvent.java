package elhamri.youssef.orderservice.event;

import elhamri.youssef.orderservice.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@Getter
@AllArgsConstructor
public class OrderCreatedEvent {
    private String orderId;
    private Date createdAt;
    private Date deliveredAt;
    private String deliveryAddress;
    private OrderStatus status;
    private String customerId;
}
