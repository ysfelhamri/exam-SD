package elhamri.youssef.orderservice.query.feign;

import elhamri.youssef.orderservice.query.models.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductRestRepository {

    @GetMapping("/query/products/{id}")
    Product findProductById(@PathVariable String id);

    @GetMapping("/query/products/all")
    PagedModel<Product> getAllProducts();
}
