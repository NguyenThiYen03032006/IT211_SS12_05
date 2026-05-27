package com.it211_ss12_05;

import com.it211_ss12_05.controller.ProductController;
import com.it211_ss12_05.model.Product;
import com.it211_ss12_05.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void testGetAll_ReturnsHttp200AndJsonArray() throws Exception {
        Mockito.when(productService.getAllProducts()).thenReturn(Arrays.asList(
                new Product(1L, "P1", 10.0, 2)
        ));

        mockMvc.perform(get("/api/products").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testGetById_NotFound_ReturnsStatus404() throws Exception {
        Mockito.when(productService.getProductById(99L)).thenThrow(new RuntimeException("Not found"));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testPost_ReturnsStatus201AndBodyContainsId() throws Exception {
        Product savedProduct = new Product(10L, "New P", 50.0, 5);
        Mockito.when(Mockito.any(Product.class)).thenReturn(savedProduct);

        String jsonBody = "{\"name\":\"New P\",\"price\":50.0,\"quantity\":5}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10));
    }

    @Test
    void testDelete_ReturnsStatus204NoContent() throws Exception {
        Mockito.doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());
    }
}