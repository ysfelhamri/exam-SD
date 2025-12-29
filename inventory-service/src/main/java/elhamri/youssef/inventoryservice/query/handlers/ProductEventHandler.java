package elhamri.youssef.inventoryservice.query.handlers;

import elhamri.youssef.inventoryservice.events.ProductCreatedEvent;
import elhamri.youssef.inventoryservice.events.ProductStateUpdatedEvent;
import elhamri.youssef.inventoryservice.query.entities.Product;
import elhamri.youssef.inventoryservice.query.repositories.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProductEventHandler {
    private ProductRepository productRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    public ProductEventHandler(ProductRepository productRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.productRepository = productRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(ProductCreatedEvent event){
        Product product = Product.builder()
                .id(event.getProductId())
                .name(event.getName())
                .price(event.getPrice())
                .quantity(event.getQuantity())
                .state(event.getState())
                .build();
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductStateUpdatedEvent event){
        Product product = productRepository.findById(event.getProductId()).get();
        product.setState(event.getState());
        productRepository.save(product);
    }
}
