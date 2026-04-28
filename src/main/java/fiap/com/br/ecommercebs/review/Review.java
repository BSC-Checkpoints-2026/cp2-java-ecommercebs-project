package fiap.com.br.ecommercebs.review;

import fiap.com.br.ecommercebs.order.Order;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;

    @Size(max = 255)
    private String comment;

    @NotNull
    @PastOrPresent
    private LocalDate reviewDate;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

}
