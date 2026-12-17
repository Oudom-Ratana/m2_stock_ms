package kh.edu.istad.m2stockms.mapper;

import kh.edu.istad.m2stockms.dto.CategoryResponse;
import kh.edu.istad.m2stockms.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse mapCategoryToCategoryResponse(Category category);
}
