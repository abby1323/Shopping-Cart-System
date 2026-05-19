package com.demoproject.dreamshoppers.service.product;

import com.demoproject.dreamshoppers.dto.ProductDto;
import com.demoproject.dreamshoppers.model.Product;
import com.demoproject.dreamshoppers.request.AddProductRequest;
import com.demoproject.dreamshoppers.request.UpdateProductRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest productRequest);
    Product getProductById(Long id);
    void deleteProductById(Long id);
    Product updateProduct(UpdateProductRequest request, Long productId);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    List<Product> getProductByBrand(String brand);
    List<Product> getProductByCategoryAndBrand(String category,String brand);
    List<Product> getProductByName(String name);
    List<Product> getProductByBrandAndName(String category,String name);
    Long countProductByBrandAndName(String brand,String name);

    List<ProductDto> getConvertedProducts(List<Product> products);

    ProductDto convertToProductDto(Product product);
}
