package elhamri.youssef.orderservice.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerCreatedEvent {
    private String customerId;
    private String name;
}
