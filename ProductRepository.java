package com.example.product.repository;
import com.example.product.entity.Product;import org.springframework.data.jpa.repository.JpaRepository;import org.springframework.data.domain.Pageable;import java.math.BigDecimal;import java.util.List;
public interface ProductRepository extends JpaRepository<Product,Integer>{
 List<Product> findByPriceGreaterThanEqual(BigDecimal minPrice);
 List<Product> findByCategoryIgnoreCase(String category);
 List<Product> findAllByOrderByQuantityDesc(Pageable pageable);
}
