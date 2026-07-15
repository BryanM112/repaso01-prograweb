package ec.ups.edu.icc.repaso01.services;

import java.math.BigDecimal;
import java.util.List;

import javax.swing.text.html.parser.Entity;

import org.springframework.stereotype.Service;

import ec.ups.edu.icc.repaso01.dtos.OperationResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductsResponseDto;
import ec.ups.edu.icc.repaso01.entities.ProductEntity;
import ec.ups.edu.icc.repaso01.exceptions.ConflictException;
import ec.ups.edu.icc.repaso01.exceptions.NotFoundException;
import ec.ups.edu.icc.repaso01.mappers.ProductMapper;
import ec.ups.edu.icc.repaso01.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }



    @Override
    public List<ProductResponseDto> findAll() {
        
        return productRepository.findAll().stream().map(ProductMapper::toModelFromEntity).map(ProductMapper::toResponse).toList();
    }



    @Override
    public ProductsResponseDto findByActive() {
        
        List<ProductResponseDto> productos = productRepository.findByActive("S")
        .stream().map(ProductMapper::toModelFromEntity).map(ProductMapper::toResponse).toList();
        
        return new ProductsResponseDto(
            productos.size(),
            productos
        );

        
    }



    @Override
    public ProductsResponseDto findByActiveAndPriceGreaterThanAndStockLessThan() {
        List<ProductResponseDto> productos = productRepository.findByActiveAndPriceGreaterThanAndStockLessThan("S", BigDecimal.valueOf(500), 10)
        .stream().map(ProductMapper::toModelFromEntity).map(ProductMapper::toResponse).toList();

        return new ProductsResponseDto(
            productos.size(), 
            productos
        );
    }



    @Override
    public ProductsResponseDto findByCategoryIgnoreCase(String categoria) {
        List<ProductResponseDto> productos = productRepository.findByCategoryIgnoreCaseAndActive(categoria, "S")
        .stream().map(ProductMapper::toModelFromEntity).map(ProductMapper::toResponse).toList();

        return new ProductsResponseDto(
            productos.size(),
            productos
        );

    }



    @Override
    public OperationResponseDto deactivateProduct(Long id) {
        ProductEntity entity = productRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Product not found"));

        if("N".equalsIgnoreCase(entity.getActive())){
            throw new ConflictException("Porduct is already deactivated");
        }

        entity.setActive("N");

        productRepository.save(entity);

        return new OperationResponseDto("Product deactivated succesfully");
    }



    
    
}
