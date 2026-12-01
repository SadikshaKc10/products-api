
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();
    private List<Physical> physicals = new ArrayList<>();

    private Long nextId = 1L;
    private Long nextPhysicalId = 1L;

    private Long nextDigitalId = 1L;
    private List<Digital> digitals = new ArrayList<>();

    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }

    // Add product
    public Product addProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // Delete product
    public void deleteProduct(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    // Find product by name
    public List<Product> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    // Get all physical products
    public List<Physical> getAllPhysical() {
        return physicals;
    }

    // Add physical product
    public Physical addPhysical(Physical physical) {
        physical.setId(nextPhysicalId++);
        physicals.add(physical);
        return physical;
    }
    private List<Digital> digitalProducts = new ArrayList<>();

    public Digital addDigital(Digital digital) {
        digital.setId(nextDigitalId++);
        digitalProducts.add(digital);
        return digital;
    }
    // Get physical product by ID
    public Optional<Physical> getPhysicalById(Long id) {
        return physicals.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // Delete physical product
    public void deletePhysical(Long id) {
        physicals.removeIf(p -> p.getId().equals(id));
    }
}
