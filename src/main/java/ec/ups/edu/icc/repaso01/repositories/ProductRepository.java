package ec.ups.edu.icc.repaso01.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ec.ups.edu.icc.repaso01.entities.ProductEntity;

import java.math.BigDecimal;
import java.util.List;


@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByActive(String active);
    List<ProductEntity> findByActiveAndPriceGreaterThanAndStockLessThan(String active, BigDecimal price, Integer stock);
    List<ProductEntity> findByCategoryIgnoreCaseAndActive(String category, String active);
    
 
    
}
