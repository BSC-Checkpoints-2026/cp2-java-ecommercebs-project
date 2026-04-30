package fiap.com.br.ecommercebs.order;

import fiap.com.br.ecommercebs.customer.Customer;
import fiap.com.br.ecommercebs.customer.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

        return new OrderResponse(
                saved.getId(),
                saved.getDescription(),
                saved.getTotalAmount(),
                saved.getStatus(),
                saved.getOrderDate(),
                saved.getCustomer().getId(),
                saved.getCustomer().getName()
        );
    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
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

    public List<OrderResponse> findByStatus(OrderStatus status) {
        return repository.findByStatus(status).stream().map(this::toResponse).toList();
    }

    public List<OrderResponse> findByDescription(String description) {
        return repository.findByDescription(description)
                .stream()
                .map(this::toResponse)
                .toList();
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
