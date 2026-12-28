package com.company.product.service;

import com.company.product.dto.CouponDto;
import com.company.product.entity.Product;
import com.company.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceUnitTest {

    private static final String CODE = "code";

    @Mock
    private ProductRepository productRepository;

    @Mock
    private RestClient restClient;

    @Mock
    private RestClient.RequestHeadersUriSpec<?> uriSpec;

    @Mock
    private RestClient.RequestHeadersSpec<?> headersSpec;

    @Mock
    private RestClient.ResponseSpec responseSpec;

    @InjectMocks
    private ProductService productService;

    @Test
    void givenNullCouponWhenCreateProductThenSaveProductWithoutDiscount() {
        stubCouponLookup(null);

        when(productRepository
                .save(any(Product.class)))
                .thenAnswer(returnsFirstArg());

        var actual = productService.create(getProduct());
        var expectedPrice = BigDecimal.TEN;

        assertEquals(expectedPrice, actual.getPrice());

        verify(productRepository)
                .save(any(Product.class));
    }

    @Test
    void givenNullCouponCodeWhenCreateProductThenSaveProductWithoutDiscount() {
        stubCouponLookup(new CouponDto());

        when(productRepository
                .save(any(Product.class)))
                .thenAnswer(returnsFirstArg());

        var actual = productService.create(getProduct());
        var expectedPrice = BigDecimal.TEN;

        assertEquals(expectedPrice, actual.getPrice());

        verify(productRepository)
                .save(any(Product.class));
    }

    @Test
    void givenValidCouponCodeWhenCreateProductThenSaveProductWithDiscount() {
        stubCouponLookup(CouponDto.builder()
                .discount(BigDecimal.ONE)
                .build());

        when(productRepository
                .save(any(Product.class)))
                .thenAnswer(returnsFirstArg());

        var actual = productService.create(getProduct());
        var expectedPrice = BigDecimal.valueOf(9);

        assertEquals(expectedPrice, actual.getPrice());

        verify(productRepository)
                .save(any(Product.class));
    }

    private void stubCouponLookup(CouponDto coupon) {
        doReturn(uriSpec).when(restClient).get();
        doReturn(headersSpec).when(uriSpec).uri(any(Function.class));
        doReturn(responseSpec).when(headersSpec).retrieve();
        doReturn(coupon).when(responseSpec).body(CouponDto.class);
    }

    private Product getProduct() {
        return Product.builder()
                .price(BigDecimal.TEN)
                .couponCode(CODE)
                .build();
    }

}