package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.ProductEntity;
import com.hnkharade.harshad.jpaTutorial.repositories.ProductRepository;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class HospitalManagementSystemApplicationTests {

	@Autowired
	ProductRepository productRepository;
    @Autowired
    private EntityManagerFactory entityManagerFactory;

//	@Test
//	void contextLoads() {
//	}

	@Test
	void testRepository() {
		ProductEntity productEntity = ProductEntity.builder()
				.sku("nestle234")
				.title("Nestle Chocolate")
				.price(BigDecimal.valueOf(123.45))
				.quantity(12)
				.build();

		ProductEntity savedProductEntity = productRepository.save(productEntity);
		System.out.println(savedProductEntity);
	}

	@Test
	void getRepository() {
		List<ProductEntity> productByTitle = productRepository.findByTitle("Pepsi");
		System.out.println(productByTitle);

		List<ProductEntity> productByPriceGreaterThan = productRepository.findByPriceGreaterThan(BigDecimal.valueOf(10));
		System.out.println(productByPriceGreaterThan);

        List<ProductEntity> productsByDateAndTime = productRepository.findByCreatedAtAfter(LocalDateTime.of(2025, 1, 1, 0, 0, 0));
		System.out.println(productsByDateAndTime);

		Optional<ProductEntity> productByTitleAndPrice = productRepository.findByTitleAndPrice("Coca Cola", BigDecimal.valueOf(34.4));
		if(productByTitleAndPrice.isPresent()) System.out.println(productByTitleAndPrice);

		List<ProductEntity> productByTitleLike = productRepository.findByTitleLike("%Coca%");
		System.out.println(productByTitleLike);

		List<ProductEntity> productByTitleContainingIgnoreCase = productRepository.findByTitleContainingIgnoreCase("Pepsi");
		System.out.println(productByTitleContainingIgnoreCase);
	}

}
