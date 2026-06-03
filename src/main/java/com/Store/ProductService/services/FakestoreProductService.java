package com.Store.ProductService.services;

import com.Store.ProductService.dtos.FakeStoreProductDto;
import com.Store.ProductService.exceptions.ProductNotFoundException;
import com.Store.ProductService.models.Category;
import com.Store.ProductService.models.Product;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;

import javax.management.InstanceNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class FakestoreProductService implements ProductService{

    RestTemplate restTemplate;

    FakestoreProductService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    @Override
    public Product getProductById(Long id) throws ProductNotFoundException{
       FakeStoreProductDto fakeStoreProductDto= restTemplate.getForObject("https://fakestoreapi.com/products/"+id, FakeStoreProductDto.class);
        if(fakeStoreProductDto ==null ){
            throw new ProductNotFoundException(100L,"Product with id not found"+id);
        }
       return productConvertFakestoreProductDtoToProduct(fakeStoreProductDto);
    }

    private Product productConvertFakestoreProductDtoToProduct(
            FakeStoreProductDto fakeStoreProductDto) {

        Product product = new Product();

        product.setId(fakeStoreProductDto.getId());
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setDesc(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());

        Category category = new Category();
        category.setTitle(fakeStoreProductDto.getCategory());

        product.setCategory(category);

        return product;
    }
    @Override
    public List<Product> getAllProducts(){
       FakeStoreProductDto []fakeStoreProductDtoList=restTemplate.getForObject("https://fakestoreapi.com/products/", FakeStoreProductDto[].class);
       List<Product> products=new ArrayList<>();
       for(FakeStoreProductDto fakeStoreProductDto:fakeStoreProductDtoList){
           products.add(productConvertFakestoreProductDtoToProduct(fakeStoreProductDto));
       }
       return products;
    }
      @Override
    public Product replaceProduct(Long id, Product product) {
        FakeStoreProductDto fakeStoreProductDto=new FakeStoreProductDto();
        fakeStoreProductDto.setTitle(product.getTitle());
        fakeStoreProductDto.setDescription(product.getDesc());
        fakeStoreProductDto.setPrice(product.getPrice());
        RequestCallback requestCallback = restTemplate.httpEntityCallback(fakeStoreProductDto,FakeStoreProductDto.class);
        ResponseExtractor<ResponseEntity<FakeStoreProductDto>> responseExtractor = restTemplate.responseEntityExtractor(FakeStoreProductDto.class);
        FakeStoreProductDto fakeStoreProductDto1= restTemplate.execute("https://fakestoreapi.com/products/"+id, HttpMethod.PUT, requestCallback, responseExtractor).getBody();

        return productConvertFakestoreProductDtoToProduct(fakeStoreProductDto1);
    }

}
