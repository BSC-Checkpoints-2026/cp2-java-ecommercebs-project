package fiap.com.br.ecommercebs.order;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public OrderResponse create(@RequestBody @Valid OrderRequest order) {
        return service.create(order);
    }

    @GetMapping
    public List<OrderResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("{id}")
    public OrderResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

}
