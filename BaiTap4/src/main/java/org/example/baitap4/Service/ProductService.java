package org.example.baitap4.Service;

import org.example.baitap4.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    public ProductService() {
        products.add(new Product(1, "Laptop", 15000000));
        products.add(new Product(2, "Mouse", 250000));
        products.add(new Product(3, "Keyboard", 5000000));
    }
    public List<Product> getAllProducts() {
        return products;
    }
}
