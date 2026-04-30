package fiap.com.br.ecommercebs.review;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService service;

    @PostMapping
    public ReviewResponse create(@RequestBody @Valid ReviewRequest review) {
        return service.create(review);
    }

    @GetMapping
    public Page<ReviewResponse> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

    @GetMapping("{id}")
    public ReviewResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("{id}")
    public ReviewResponse update(@RequestBody @Valid ReviewRequest review, @PathVariable Long id) {
        return service.update(review, id);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/rating")
    public Page<ReviewResponse> findByRating(
            @RequestParam Integer rating,
            Pageable pageable
    ) {
        return service.findByRating(rating, pageable);
    }

    @GetMapping("/order/{orderId}")
    public Page<ReviewResponse> findByOrderId(
            @PathVariable Long orderId,
            Pageable pageable
    ) {
        return service.findByOrderId(orderId, pageable);
    }
}
