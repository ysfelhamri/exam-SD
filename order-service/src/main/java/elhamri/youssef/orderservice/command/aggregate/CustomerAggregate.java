package elhamri.youssef.orderservice.command.aggregate;

import elhamri.youssef.orderservice.command.command.AddCustomerCommand;
import elhamri.youssef.orderservice.event.CustomerCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CustomerAggregate {
    @AggregateIdentifier
    private String customerId;
    private String name;

    public CustomerAggregate() {
    }

    public CustomerAggregate(AddCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getName()

        ));
    }
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event){
        this.customerId = event.getCustomerId();
        this.name = event.getName();
    }
}
