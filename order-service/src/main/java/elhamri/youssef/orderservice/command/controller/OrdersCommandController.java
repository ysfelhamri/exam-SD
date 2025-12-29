package elhamri.youssef.orderservice.command.controller;

import elhamri.youssef.orderservice.command.command.AddCustomerCommand;
import elhamri.youssef.orderservice.command.command.AddOrderCommand;
import elhamri.youssef.orderservice.dtos.AddNewCustomerRequestDTO;
import elhamri.youssef.orderservice.dtos.AddNewOrderRequestDTO;
import elhamri.youssef.orderservice.enums.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/orders")
public class OrdersCommandController {
    private CommandGateway commandGateway;

    public OrdersCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewOrder(@RequestBody AddNewOrderRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new AddOrderCommand(
                UUID.randomUUID().toString(),
                new Date(),
                new Date(),
                request.deliveryAddress(),
                OrderStatus.CREATED,
                request.clientId()
        ));
        return response;
    }
}
