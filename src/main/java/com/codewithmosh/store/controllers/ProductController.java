package com.codewithmosh.store.controllers;


import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.mappers.ProductMapper;
import com.codewithmosh.store.repositories.CategoryRepository;
import com.codewithmosh.store.repositories.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


   public ProductController(ProductRepository productRepository , ProductMapper productMapper) {
       this.productRepository = productRepository;
       this.productMapper = productMapper;

   }

   @GetMapping("")
    public List<ProductDto> getProducts(
           @RequestParam(required = false,defaultValue ="name") String sort
   ) {
       if(! Set.of("id", "name","categoryId").contains(sort))
           sort="name";
        return productRepository.findAll(Sort.by(sort)
        ).stream().map(productMapper::productToProductDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable Long id) {
      var product = productRepository.findById(id).orElse(null);
      if(product == null) {
          ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(productMapper.productToProductDto(product));
    }



    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto request) {
       var prod=productRepository.findById(id).orElse(null);
       if(prod == null) {
            ResponseEntity.notFound().build();
       }
       productMapper.update(request,prod);
       productRepository.save(prod);
       var prodDto=productMapper.productToProductDto(prod);
       return ResponseEntity.ok(prodDto);

    }





}
