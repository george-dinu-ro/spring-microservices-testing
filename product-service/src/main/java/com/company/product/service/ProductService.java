package com.company.product.service;

import com.company.product.dto.CouponDto;
import com.company.product.entity.Product;
import com.company.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriBuilder;

import java.net.URI;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final RestClient restClient;

    public Product create(Product product) {
        var coupon = getCoupon(product);

        if (Objects.nonNull(coupon) && Objects.nonNull(coupon.getDiscount())) {
            product.setPrice(product.getPrice().subtract(coupon.getDiscount()));
        }

        return productRepository.save(product);
    }

    private static URI toUri(UriBuilder builder, Product product) {
        return builder.path("/api/v1/coupons")
                .queryParam("code", product.getCouponCode())
                .build();
    }

    private CouponDto getCoupon(Product product) {
        return restClient
                .get()
                .uri(builder -> toUri(builder, product))
                .retrieve()
                .body(CouponDto.class);
    }

}
