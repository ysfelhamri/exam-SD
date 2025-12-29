package elhamri.youssef.orderservice.dtos;

public record AddNewOrderLineRequestDTO(int quantity, double unitPrice, double discount, String orderId,String productId) {
}
