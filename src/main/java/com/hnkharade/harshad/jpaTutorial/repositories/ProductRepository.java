package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.entities.ProductEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

//    List<ProductEntity> findByOrderByPrice();
    List<ProductEntity> findBy(Sort sort);

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByPriceGreaterThan(BigDecimal price);

    List<ProductEntity> findByCreatedAtAfter(LocalDateTime after);

    List<ProductEntity> findByTitleLike(String titile);

    List<ProductEntity> findByTitleContainingIgnoreCase(String title);


//    custom query
    @Query("select e from ProductEntity e where e.title=?1 and e.price=?2")
    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);

    List<ProductEntity> findByTitleOrderByPrice(String title);

    Sort price(BigDecimal price);
}
