package fiap.com.br.ecommercebs.customer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<CustomerResponse> findAll() {
        return service.findAll();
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
    public List<CustomerResponse> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/status")
    public List<CustomerResponse> findByStatus(@RequestParam Boolean active) {
        return service.findByStatus(active);
    }
}
