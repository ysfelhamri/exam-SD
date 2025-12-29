package elhamri.youssef.inventoryservice.commands.controllers;

import elhamri.youssef.inventoryservice.commands.command.AddProductCommand;
import elhamri.youssef.inventoryservice.dtos.AddNewProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/products")
public class ProductCommandController {
    private CommandGateway commandGateway;

    public ProductCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewProductRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new AddProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity()
        ));
        return response;
    }
}
