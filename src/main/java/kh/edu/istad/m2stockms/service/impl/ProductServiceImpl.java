package kh.edu.istad.m2stockms.service.impl;

import kh.edu.istad.m2stockms.dto.ProductResponse;
import kh.edu.istad.m2stockms.mapper.ProductMapper;
import kh.edu.istad.m2stockms.repository.ProductRepository;
import kh.edu.istad.m2stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

//    @Override
//    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity) {
//        return productRepository.findAvailableProducts(isAvailable, quantity).stream().map(
//                productMapper::mapProductToProductResponse
//        ).toList();
//    }
}
