package kh.edu.istad.m2stockms.mapper;

import kh.edu.istad.m2stockms.dto.ProductResponse;
import kh.edu.istad.m2stockms.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse mapProductToProductResponse(Product product);
}
