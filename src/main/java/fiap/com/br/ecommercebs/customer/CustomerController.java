package fiap.com.br.ecommercebs.customer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse createCustomer(@RequestBody @Valid CustomerRequest customer) {
        return service.createCustomer(customer);
    }

    @GetMapping
    public Page<CustomerResponse> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

    @GetMapping("{id}")
    public CustomerResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("{id}")
    public CustomerResponse update(@PathVariable Long id, @RequestBody @Valid CustomerRequest customer) {
        return service.update(id, customer);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/search")
    public Page<CustomerResponse> searchByName(
            @RequestParam String name,
            Pageable pageable
    ) {
        return service.searchByName(name, pageable);
    }

    @GetMapping("/status")
    public Page<CustomerResponse> findByStatus(
            @RequestParam Boolean active,
            Pageable pageable
    ) {
        return service.findByStatus(active, pageable);
    }
}
