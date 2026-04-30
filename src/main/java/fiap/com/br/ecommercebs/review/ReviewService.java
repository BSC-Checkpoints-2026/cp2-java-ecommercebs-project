package fiap.com.br.ecommercebs.review;

import fiap.com.br.ecommercebs.order.Order;
import fiap.com.br.ecommercebs.order.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository repository;
    private final OrderRepository orderRepository;

    public ReviewResponse create(ReviewRequest request) {
        Order order = findOrderById(request.orderId());
        Review review = Review.builder()
                .rating(request.rating())
                .comment(request.comment())
                .reviewDate(request.reviewDate())
                .order(order)
                .build();

        Review saved = repository.save(review);

        return new ReviewResponse(
                saved.getId(),
                saved.getRating(),
                saved.getComment(),
                saved.getReviewDate(),
                saved.getOrder().getId()
        );
    }

    private Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer com id: " + id + " não encontrado!"
                ));
    }

}
