package fiap.com.br.ecommercebs.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record OrderRequest(

        @NotBlank
        String description,

        @NotNull
        @Positive
        Double totalAmount,

        @NotNull
        OrderStatus status,

        @NotNull
        @PastOrPresent
        LocalDate orderDate,

        @NotNull
        Long customerId

) {}