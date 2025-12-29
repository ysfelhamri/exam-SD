package elhamri.youssef.orderservice.command.controller;

import elhamri.youssef.orderservice.command.command.AddCustomerCommand;
import elhamri.youssef.orderservice.dtos.AddNewCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/customers")
public class CustomerCommandController {
    private CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewCustomerRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new AddCustomerCommand(
                UUID.randomUUID().toString(),
                request.name()
        ));
        return response;
    }
}
