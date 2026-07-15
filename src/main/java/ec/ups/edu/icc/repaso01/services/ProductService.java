package ec.ups.edu.icc.repaso01.services;

import java.util.List;

import ec.ups.edu.icc.repaso01.dtos.OperationResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductsResponseDto;
import ec.ups.edu.icc.repaso01.repositories.ProductRepository;

public interface ProductService {
    List<ProductResponseDto> findAll();
    ProductsResponseDto findByActive();
    ProductsResponseDto findByActiveAndPriceGreaterThanAndStockLessThan();
    ProductsResponseDto findByCategoryIgnoreCase(String categoria);
    OperationResponseDto deactivateProduct(Long id);
}
