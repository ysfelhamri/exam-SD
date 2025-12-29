package elhamri.youssef.orderservice.command.command;


import elhamri.youssef.orderservice.enums.OrderStatus;
import elhamri.youssef.orderservice.query.entities.Order;
import elhamri.youssef.orderservice.query.models.Product;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;

@Getter
@AllArgsConstructor
public class AddOrderLineCommand {
    @TargetAggregateIdentifier
    private String id;
    private int quantity;
    private double unitPrice;
    private double discount;
    private String orderId;
    private String productId;
}
