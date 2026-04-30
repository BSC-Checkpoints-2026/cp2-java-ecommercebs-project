package fiap.com.br.ecommercebs.review;

import fiap.com.br.ecommercebs.order.Order;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ReviewRequest(
    @NotNull
    @Min(1) @Max(5)
    Integer rating,

    @Size(max = 255)
    String comment,

    @NotNull
    @PastOrPresent
    LocalDate reviewDate,

    @NotNull
    Long orderId
) {
}
