package fiap.com.br.ecommercebs.order;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
    public Page<OrderResponse> findAll(Pageable pageable) {
        return service.findAll(pageable);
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

    @GetMapping("/status")
    public Page<OrderResponse> findByStatus(
            @RequestParam OrderStatus status,
            Pageable pageable
    ) {
        return service.findByStatus(status, pageable);
    }

    @GetMapping("/search")
    public Page<OrderResponse> findByDescription(
            @RequestParam String description,
            Pageable pageable
    ) {
        return service.findByDescription(description, pageable);
    }

    @GetMapping("/summary")
    public List<OrderSummary> summary() {
        return service.getSummary();
    }
}
