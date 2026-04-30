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

    @PutMapping("{id}")
    public OrderResponse update(@PathVariable Long id, @RequestBody @Valid OrderRequest order) {
        return service.update(id, order);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("status")
    public List<OrderResponse> findByStatus(@RequestParam OrderStatus status) {
        return service.findByStatus(status);
    }

    @GetMapping("description")
    public List<OrderResponse> findByDescription(@RequestParam String description) {
        return service.findByDescription(description);
    }
}
