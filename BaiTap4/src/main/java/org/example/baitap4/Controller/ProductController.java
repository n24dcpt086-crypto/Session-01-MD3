package org.example.baitap4.Controller;



import org.example.baitap4.Model.Product;
import org.example.baitap4.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
    @RestController
    @RequestMapping("/api")
    public class ProductController {
        private final ProductService productService;

        @Autowired
        public ProductController(ProductService productService) {
            this.productService = productService;
        }

        @GetMapping("/products")
        public List<Product> getAllProducts() {
            return productService.getAllProducts();
        }
}
