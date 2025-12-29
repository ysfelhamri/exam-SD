package elhamri.youssef.orderservice.command.controller;

import elhamri.youssef.orderservice.command.command.AddOrderCommand;
import elhamri.youssef.orderservice.command.command.AddOrderLineCommand;
import elhamri.youssef.orderservice.dtos.AddNewOrderLineRequestDTO;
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
@RequestMapping("/command/orderLines")
public class OrdersLineCommandController {
    private CommandGateway commandGateway;

    public OrdersLineCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewOrder(@RequestBody AddNewOrderLineRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new AddOrderLineCommand(
                UUID.randomUUID().toString(),
                request.quantity(),
                request.unitPrice(),
                request.discount(),
                request.orderId(),
                request.productId()
        ));
        return response;
    }
}
