package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductServiceTest {
    @Test
    public void search_withNoFilters_shouldReturn_allProducts() {
        Product featured = new Product(1, "Elden Ring", new BigDecimal("59.99"), 1, "Featured game", "RPG", 40,
                true, "elden-ring.jpg");
        Product notFeatured = new Product(2, "Halo Infinite", new BigDecimal("59.99"), 1, "Not a featured game",
                "Shooter", 35, false, "halo-infinite.jpg");

        ProductRepository productRepository = mock(ProductRepository.class);
        when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));

        ProductService productService = new ProductService(productRepository);

        List<Product> actual = productService.search(null, null, null, null);

        assertEquals(2, actual.size(), "Because search should return products that are not featured too.");
    }

    @Test
    public void update_shouldSave_theStock() {
        Product existing = new Product(1, "Elden Ring", new BigDecimal("59.99"), 1,
                "RPG game", "RPG", 50, true, "elden-ring.jpg");
        Product changes = new Product(1, "Elden Ring", new BigDecimal("45.99"), 1,
                "RPG game", "RPG", 40, true, "elden-ring.jpg");

        ProductRepository productRepository = mock(ProductRepository.class);
        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        when(productRepository.save(existing)).thenReturn(existing);

        ProductService productService = new ProductService(productRepository);

        Product actual = productService.update(1, changes);

        assertEquals(40, actual.getStock(), "Because update should save the new stock.");
    }

}