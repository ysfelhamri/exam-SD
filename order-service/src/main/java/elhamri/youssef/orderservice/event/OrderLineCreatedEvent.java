package elhamri.youssef.orderservice.event;

import elhamri.youssef.orderservice.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@Getter
@AllArgsConstructor
public class OrderLineCreatedEvent {
    private String orderLineId;
    private int quantity;
    private double unitPrice;
    private double discount;
    private String orderId;
    private String productId;
}
