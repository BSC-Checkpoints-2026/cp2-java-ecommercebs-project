package fiap.com.br.ecommercebs.customer;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer customer = Customer.builder()
                .name(request.name())
                .email(request.email())
                .cpf(request.cpf())
                .phone(request.phone())
                .active(request.active())
                .build();

        Customer saved = repository.save(customer);

        return new CustomerResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getCpf(),
                saved.getPhone(),
                saved.getActive()
        );
    }

    public List<CustomerResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CustomerResponse findById(Long id) {
        Customer customer = findCustomerById(id);
        return toResponse(customer);
    }

    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = findCustomerById(id);

        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setCpf(request.cpf());
        customer.setPhone(request.phone());
        customer.setActive(request.active());

        return toResponse(repository.save(customer));
    }

    public void delete(Long id) {
        Customer customer = findCustomerById(id);
        repository.delete(customer);
    }

    public List<CustomerResponse> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<CustomerResponse> findByStatus(Boolean active) {
        return repository.findByActive(active)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getCpf(),
                customer.getPhone(),
                customer.getActive()
        );
    }

    private Customer findCustomerById(Long id) {
        return repository.findById(id)
                .orElseThrow(
                    () -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Customer com id: " + id + " Não encontrado!"
                    )
                );
    }

}
