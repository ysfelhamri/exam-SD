package elhamri.youssef.orderservice.query.entities;


import elhamri.youssef.orderservice.query.models.Product;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class OrderLine {
    @Id
    private String id;
    private int quantity;
    private double unitPrice;
    private double discount;
    @ManyToOne
    private Order order;
    @Transient
    private Product product;
}
