package fiap.com.br.ecommercebs.order;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderRepository extends JpaRepository<Order, Long> {

     Page<Order> findByStatus(OrderStatus status, Pageable pageable);

     Page<Order> findByDescriptionContainingIgnoreCase(String description, Pageable pageable);
}
