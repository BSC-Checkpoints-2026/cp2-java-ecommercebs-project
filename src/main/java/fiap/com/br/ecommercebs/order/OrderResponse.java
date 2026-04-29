package fiap.com.br.ecommercebs.order;

import fiap.com.br.ecommercebs.customer.Customer;

import java.time.LocalDate;

public record OrderResponse(
    Long id,
    String description,
    Double totalAmount,
    OrderStatus orderStatus,
    LocalDate orderDate,
    Long customerId,
    String customerName
) {
}
