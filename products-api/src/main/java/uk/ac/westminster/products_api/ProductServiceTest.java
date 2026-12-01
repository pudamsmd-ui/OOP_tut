package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private DigitalProduct ebook;

    @BeforeEach
    void setUp() {
        ebook = new DigitalProduct(1L, "E-book", 9.99, "https://example.com/e", 2.0);
    }

    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook));
        assertEquals(1, service.getAllProducts().size());
    }

    @Test
    void shouldReturnProductWhenIdExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));
        assertEquals("E-book", service.getProductById(1L).getName());
    }

    @Test
    void shouldThrowWhenIdDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.getProductById(99L));
    }

    @Test
    void shouldSaveNewProduct() {
        when(repository.save(ebook)).thenReturn(ebook);
        Product saved = service.addProduct(ebook);
        assertSame(ebook, saved);
        verify(repository).save(ebook);
    }

    @Test
    void shouldDeleteWhenProductExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));
        service.deleteProduct(1L);
        verify(repository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(99L));
        verify(repository, never()).delete(99L);
    }
}