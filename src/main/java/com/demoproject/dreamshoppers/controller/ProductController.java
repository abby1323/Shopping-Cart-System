package com.demoproject.dreamshoppers.controller;

import com.demoproject.dreamshoppers.dto.ProductDto;
import com.demoproject.dreamshoppers.exceptions.AlreadyExistsException;
import com.demoproject.dreamshoppers.exceptions.ResourceNotFoundException;
import com.demoproject.dreamshoppers.model.Category;
import com.demoproject.dreamshoppers.model.Product;
import com.demoproject.dreamshoppers.request.AddProductRequest;
import com.demoproject.dreamshoppers.request.UpdateProductRequest;
import com.demoproject.dreamshoppers.response.ApiResponse;
import com.demoproject.dreamshoppers.service.category.ICategoryService;
import com.demoproject.dreamshoppers.service.product.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("${api.prefix}/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        List<ProductDto> productDtos = productService.getConvertedProducts(products);
        return ResponseEntity.ok(new ApiResponse("Success",productDtos));
    }

    @GetMapping("/product/{id}/product")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Long id){
        try {
            Product product = productService.getProductById(id);
            ProductDto productDto = productService.convertToProductDto(product);
            return ResponseEntity.ok(new ApiResponse("Success", productDto));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse(e.getMessage(),id));
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addProducts(@RequestBody AddProductRequest product){
        try{
            Product newProduct = productService.addProduct(product);
            ProductDto productDto = productService.convertToProductDto(newProduct);
            return ResponseEntity.ok(new ApiResponse("Add product success",productDto));
        }catch (Exception e){
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(e.getMessage(),product));
        }
    }

    @PutMapping("/product/{productId}/update")
    public ResponseEntity<ApiResponse> updateProduct(@RequestBody UpdateProductRequest productRequest, @PathVariable Long productId){
        try{
            Product product = productService.updateProduct(productRequest,productId);
            ProductDto productDto = productService.convertToProductDto(product);
            return ResponseEntity.ok(new ApiResponse("Updated",productDto));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse(e.getMessage(),null));
        }
    }


    @DeleteMapping("/product/{productId}/delete")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long productId){
        try{
            productService.deleteProductById(productId);
            return ResponseEntity.ok(new ApiResponse("Deleted",null));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse(e.getMessage(),null));
        }
    }

    @GetMapping("{name}/product")
    public ResponseEntity<ApiResponse> getProductByName(@PathVariable String name){
        try {
            List<Product> products = productService.getProductByName(name);
            List<ProductDto> productDtos = productService.getConvertedProducts(products);
            if(products.isEmpty())
                return ResponseEntity.status(NOT_FOUND)
                        .body(new ApiResponse("No Product Found",name));
            return ResponseEntity.ok(new ApiResponse("Success", productDtos));
        }catch (Exception e){
            return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(e.getMessage(),name));
        }
    }






}
