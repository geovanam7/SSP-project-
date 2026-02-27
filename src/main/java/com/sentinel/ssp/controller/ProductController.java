package com.sentinel.ssp.controller;


import com.sentinel.ssp.DTO.ProductCreateRequest;
import com.sentinel.ssp.DTO.ProductResponse;
import com.sentinel.ssp.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)    // cria um product via postman/json
    public ProductResponse create(@RequestBody ProductCreateRequest request) {
        return productService.create(request);
    }
}