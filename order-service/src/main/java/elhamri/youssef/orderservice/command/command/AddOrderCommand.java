package elhamri.youssef.orderservice.command.command;


import elhamri.youssef.orderservice.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;

@Getter
@AllArgsConstructor
public class AddOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private Date createdAt;
    private Date deliveredAt;
    private String deliveryAddress;
    private OrderStatus status;
    private String customerId;
}
