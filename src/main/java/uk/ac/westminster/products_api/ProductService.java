package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public List<Physical> getAllPhysical() {
        return repository.findAll().stream()
                .filter(Physical.class::isInstance)
                .map(Physical.class::cast)
                .toList();
    }

    public Physical addPhysical(Physical physical) {
        repository.save(physical);
        return physical;
    }

    public Optional<Physical> getPhysicalById(Long id) {
        return repository.findById(id)
                .filter(Physical.class::isInstance)
                .map(Physical.class::cast);
    }

    public void deletePhysical(Long id) {
        repository.delete(id);
    }

    public Digital addDigital(Digital digital) {
        repository.save(digital);
        return digital;
    }
}
