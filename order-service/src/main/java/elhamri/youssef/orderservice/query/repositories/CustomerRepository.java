package elhamri.youssef.orderservice.query.repositories;

import elhamri.youssef.orderservice.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,String> {
}
