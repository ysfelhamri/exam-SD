package elhamri.youssef.inventoryservice.query.repositories;

import elhamri.youssef.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
}
