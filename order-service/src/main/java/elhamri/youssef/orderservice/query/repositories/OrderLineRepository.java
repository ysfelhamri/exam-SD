package elhamri.youssef.orderservice.query.repositories;

import elhamri.youssef.orderservice.query.entities.Order;
import elhamri.youssef.orderservice.query.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine,String> {
}
