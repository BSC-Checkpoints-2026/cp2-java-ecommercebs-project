package fiap.com.br.ecommercebs.review;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
    public List<ReviewResponse> findAll() {
        return service.findAll();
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
    public List<ReviewResponse> findByRating(@RequestParam Integer rating) {
        return service.findByRating(rating);
    }

    @GetMapping("/order/{orderId}")
    public List<ReviewResponse> findByOrderId(@PathVariable Long orderId) {
        return service.findByOrderId(orderId);
    }
}
