package elhamri.youssef.orderservice.query.entities;

import elhamri.youssef.orderservice.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Order {
    @Id
    private String id;
    private Date createdAt;
    private Date deliveredAt;
    private String deliveryAddress;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    @ManyToOne
    private Customer customer;
    @OneToMany
    private List<OrderLine> orderLines;
}
