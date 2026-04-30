package fiap.com.br.ecommercebs.review;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByRating(Integer rating);

    List<Review> findByOrderId(Long orderId);
}
