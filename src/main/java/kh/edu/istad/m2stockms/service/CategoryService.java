package kh.edu.istad.m2stockms.service;

import kh.edu.istad.m2stockms.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> filterCategories(String name, Sort sort);
    void updateCategoryIcon(Integer id, String icon);
    void updateCategoryName(Integer id, String name);
}
