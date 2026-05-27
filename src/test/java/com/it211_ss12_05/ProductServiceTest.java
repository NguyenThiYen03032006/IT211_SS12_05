package com.it211_ss12_05;

import com.it211_ss12_05.model.Product;
import com.it211_ss12_05.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void testGetAll_HasData_ReturnsNonEmptyList() {
        List<Product> list = productService.getAllProducts();
        assertFalse(list.isEmpty());
    }

    @Test
    void testGetById_Found_ReturnsCorrectProduct() {
        Product product = productService.getProductById(1L);
        assertNotNull(product);
        assertEquals(1L, product.getId());
    }

    @Test
    void testGetById_NotFound_ThrowsRuntimeException() {
        assertThrows(RuntimeException.class, () -> productService.getProductById(99L));
    }

    @Test
    void testAddProduct_Success_IdAssignedAutomatically() {
        Product newProduct = new Product(null, "New Product", 200.0, 5);
        Product saved = productService.addProduct(newProduct);
        assertNotNull(saved.getId());
    }

    @Test
    void testDeleteProduct_Success_SizeDecreasesByOne() {
        int originalSize = productService.getAllProducts().size();
        productService.deleteProduct(1L);
        assertEquals(originalSize - 1, productService.getAllProducts().size());
    }
}
