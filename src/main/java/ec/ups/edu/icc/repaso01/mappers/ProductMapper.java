package ec.ups.edu.icc.repaso01.mappers;

import ec.ups.edu.icc.repaso01.dtos.ProductResponseDto;
import ec.ups.edu.icc.repaso01.entities.ProductEntity;
import ec.ups.edu.icc.repaso01.models.ProductModel;

public class ProductMapper {
    
    public static ProductModel toModelFromEntity(ProductEntity entity){
        ProductModel model = new ProductModel();
        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setCategory(entity.getCategory());
        model.setPrice(entity.getPrice());
        model.setStock(entity.getStock());
        model.setActive(entity.getActive());
        return model;
    }

    public static ProductResponseDto toResponse(ProductModel model){
        ProductResponseDto response = new ProductResponseDto();
        response.setId(model.getId());
        response.setName(model.getName());
        response.setCategory(model.getCategory());
        response.setPrice(model.getPrice());
        response.setStock(model.getStock());

        return response;
    }

}
