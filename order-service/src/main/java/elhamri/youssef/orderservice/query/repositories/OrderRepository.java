package elhamri.youssef.orderservice.query.repositories;

import elhamri.youssef.orderservice.query.entities.Customer;
import elhamri.youssef.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,String> {
}
