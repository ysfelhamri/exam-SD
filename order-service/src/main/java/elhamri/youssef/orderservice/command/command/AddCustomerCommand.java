package elhamri.youssef.orderservice.command.command;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class AddCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
}
