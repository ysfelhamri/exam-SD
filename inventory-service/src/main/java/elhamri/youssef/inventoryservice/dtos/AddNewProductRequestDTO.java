package elhamri.youssef.inventoryservice.dtos;

public record AddNewProductRequestDTO(String name,
                                      double price,
                                      int quantity) {
}
