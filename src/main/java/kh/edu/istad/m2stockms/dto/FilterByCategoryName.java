package kh.edu.istad.m2stockms.dto;

import org.springframework.data.domain.Sort;

public record FilterByCategoryName(
        String name,
        Sort sort
) {
}
