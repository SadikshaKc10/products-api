package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook = new Digitalproduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor = new Physical(2L, "Monitor", 249.99, 5.4, false);

    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.findAll();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Product result = service.findById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void shouldSaveNewProduct() {
        Product notes = new Digitalproduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        when(repository.save(notes)).thenReturn(notes);

        Product result = service.addProduct(notes);

        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }

    @Test
    void shouldDeleteProductWhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(99L));

        verify(repository, never()).delete(any());
    }

    @Test
    void shouldFindProductsByName() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.findByName("Mon");

        assertEquals(1, result.size());
        assertEquals("Monitor", result.get(0).getName());
    }

    @Test
    void shouldReturnOnlyPhysicalProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Physical> result = service.getAllPhysical();

        assertEquals(1, result.size());
        assertEquals("Monitor", result.get(0).getName());
    }

    @Test
    void shouldReturnEmptyWhenIdIsNotPhysical() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Optional<Physical> result = service.getPhysicalById(1L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldSavePhysicalProduct() {
        Physical desk = new Physical(null, "Desk", 120.0, 20.0, false);

        Physical result = service.addPhysical(desk);

        verify(repository).save(desk);
        assertSame(desk, result);
    }

    @Test
    void shouldSaveDigitalProduct() {
        Digital course = new Digital(null, "Video course", 19.99, "/dl/3", "mp4");

        Digital result = service.addDigital(course);

        verify(repository).save(course);
        assertSame(course, result);
    }

    @Test
    void shouldDeletePhysicalProduct() {
        service.deletePhysical(2L);

        verify(repository).delete(2L);
    }
}
