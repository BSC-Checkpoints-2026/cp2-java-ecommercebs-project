package fiap.com.br.ecommercebs.review;

import fiap.com.br.ecommercebs.order.Order;
import fiap.com.br.ecommercebs.order.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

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

        return toResponse(saved);
    }

    public Page<ReviewResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::toResponse);
    }

    public ReviewResponse findById(Long id) {
        Review review = findReviewById(id);
        return toResponse(review);
    }

    public ReviewResponse update(ReviewRequest request, Long id) {
        Review review = findReviewById(id);
        Order order = findOrderById(id);

        review.setRating(request.rating());
        review.setComment(request.comment());
        review.setReviewDate(request.reviewDate());
        review.setOrder(order);

        return toResponse(repository.save(review));
    }

    public void delete(Long id) {
        Review review = findReviewById(id);
        repository.delete(review);
    }

    public Page<ReviewResponse> findByRating(Integer rating, Pageable pageable) {
        return repository.findByRating(rating, pageable)
                .map(this::toResponse);
    }

    public Page<ReviewResponse> findByOrderId(Long orderId, Pageable pageable) {
        return repository.findByOrderId(orderId, pageable)
                .map(this::toResponse);
    }

    private ReviewResponse toResponse(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getRating(),
                review.getComment(),
                review.getReviewDate(),
                review.getOrder().getId()
        );
    }

    private Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer com id: " + id + " não encontrado!"
                ));
    }

    private Review findReviewById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer com id: " + id + " não encontrado!"
                ));
    }

}
