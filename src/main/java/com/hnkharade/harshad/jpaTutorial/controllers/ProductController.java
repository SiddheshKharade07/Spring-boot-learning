package com.hnkharade.harshad.jpaTutorial.controllers;

import com.hnkharade.harshad.jpaTutorial.entities.ProductEntity;
import com.hnkharade.harshad.jpaTutorial.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {
    private final ProductRepository productRepository;
    private final int PAGE_SIZE = 5;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<ProductEntity> getAllProductsOrderByPrice(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "0") Integer pageNumber) {
//        sorts in descending order on the basis of req params and if same sorts by quantity
//        return productRepository.findBy(Sort.by(Sort.Direction.DESC, sortBy, "quantity"));

//        sorts descending on basis of req params and if same sorts ascending on basis of quantity
//        return productRepository.findBy(Sort.by(
//                Sort.Order.desc(sortBy),
//                Sort.Order.asc("quantity")
//        ));

        Pageable pageable = PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(sortBy));

        return productRepository.findAll(pageable).getContent();
    }
}
