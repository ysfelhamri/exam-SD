package elhamri.youssef.inventoryservice.commands.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;


@Getter
@AllArgsConstructor
public class AddProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private Double price;
    private int quantity;
}
