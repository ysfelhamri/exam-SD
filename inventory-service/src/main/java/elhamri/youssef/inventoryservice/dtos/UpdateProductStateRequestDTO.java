package elhamri.youssef.inventoryservice.dtos;

import elhamri.youssef.inventoryservice.enums.ProductState;

public record UpdateProductStateRequestDTO(String productId, ProductState state) {
}
