package elhamri.youssef.inventoryservice.commands.command;

import elhamri.youssef.inventoryservice.enums.ProductState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;


@Getter
@AllArgsConstructor
public class UpdateProductStateCommand {

    @TargetAggregateIdentifier
    private String id;
    private ProductState state;
}
