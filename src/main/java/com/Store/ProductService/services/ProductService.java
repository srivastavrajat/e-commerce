package com.Store.ProductService.services;
import java.util.*;
import com.Store.ProductService.models.Product;
import org.springframework.web.bind.annotation.RequestBody;

import javax.management.InstanceNotFoundException;

public interface ProductService {
    Product getProductById(Long id) throws InstanceNotFoundException;

    List<Product> getAllProducts();

    Product replaceProduct(Long id, Product product);
}
