package ec.ups.edu.icc.repaso01.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ec.ups.edu.icc.repaso01.dtos.OperationResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductResponseDto;
import ec.ups.edu.icc.repaso01.dtos.ProductsResponseDto;
import ec.ups.edu.icc.repaso01.services.ProductService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponseDto> findAll() {
        return productService.findAll();
    }

    @GetMapping("/active")
    public ProductsResponseDto findByActive() {
        return productService.findByActive();
    }

    @GetMapping("/low-stock-expensive")
    public ProductsResponseDto findByActiveAndPriceGreaterThanAndStockLessThan() {
        return productService.findByActiveAndPriceGreaterThanAndStockLessThan();
    }

    @GetMapping("/category/{category}")
    public ProductsResponseDto findByCategoryIgnoreCase(@PathVariable String category) {
        return productService.findByCategoryIgnoreCase(category);
    }

    @GetMapping("/{id}/deactivate")
    public OperationResponseDto deactivated(@PathVariable Long id) {
        return productService.deactivateProduct(id);
    }
    
    
    
    
    
}
