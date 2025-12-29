package elhamri.youssef.inventoryservice.dtos;

import elhamri.youssef.inventoryservice.enums.ProductState;

public record UpdateProductStatusRequestDTO(String productId, ProductState state) {
}
