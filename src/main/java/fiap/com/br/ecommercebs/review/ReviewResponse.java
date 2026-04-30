package fiap.com.br.ecommercebs.review;

import fiap.com.br.ecommercebs.order.Order;

import java.time.LocalDate;

public record ReviewResponse(
    Long id,
    Integer rating,
    String comment,
    LocalDate reviewDate,
    Order orderId
) {
}
