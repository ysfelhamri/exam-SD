package elhamri.youssef.inventoryservice.query.handlers;

import elhamri.youssef.inventoryservice.query.entities.Product;
import elhamri.youssef.inventoryservice.query.queries.GetAllProductsQuery;
import elhamri.youssef.inventoryservice.query.queries.GetProductQuery;
import elhamri.youssef.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductQueryHandler {
    private ProductRepository productRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    public ProductQueryHandler(ProductRepository productRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.productRepository = productRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductQuery query) {
        return productRepository.findById(query.getProductId()).get();
    }
}
