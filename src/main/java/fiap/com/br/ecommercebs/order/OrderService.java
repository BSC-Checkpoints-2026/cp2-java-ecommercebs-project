package fiap.com.br.ecommercebs.order;

import fiap.com.br.ecommercebs.customer.Customer;
import fiap.com.br.ecommercebs.customer.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final CustomerRepository customerRepository;

    public OrderResponse create(OrderRequest request) {
        Customer customer = findCustomerById(request.customerId());
        Order order = Order.builder()
                .description(request.description())
                .totalAmount(request.totalAmount())
                .status(request.status())
                .orderDate(request.orderDate())
                .customer(customer)
                .build();

        Order saved = repository.save(order);

        return toResponse(saved);
    }

    public Page<OrderResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::toResponse);
    }

    public OrderResponse findById(Long id) {
        Order order = findOrderById(id);
        return toResponse(order);
    }

    public OrderResponse update(Long id, OrderRequest request) {
        Order order = findOrderById(id);
        Customer customer = findCustomerById(request.customerId());

        order.setDescription(request.description());
        order.setTotalAmount(request.totalAmount());
        order.setStatus(request.status());
        order.setOrderDate(request.orderDate());
        order.setCustomer(customer);

        return toResponse(repository.save(order));
    }

    public void delete(Long id) {
        Order order = findOrderById(id);
        repository.delete(order);
    }

    public Page<OrderResponse> findByStatus(OrderStatus status, Pageable pageable) {
        return repository.findByStatus(status, pageable)
                .map(this::toResponse);
    }

    public Page<OrderResponse> findByDescription(String description, Pageable pageable) {
        return repository.findByDescriptionContainingIgnoreCase(description, pageable)
                .map(this::toResponse);
    }

    public List<OrderSummary> getSummary() {
        return repository.findAllBy();
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getDescription(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getOrderDate(),
                order.getCustomer().getId(),
                order.getCustomer().getName()
        );
    }

    private Customer findCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer com id: " + id + " não encontrado!"
                ));
    }

    private Order findOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer com id: " + id + " não encontrado!"
                ));
    }
}
