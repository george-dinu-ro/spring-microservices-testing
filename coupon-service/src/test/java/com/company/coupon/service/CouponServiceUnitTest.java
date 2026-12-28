package com.company.coupon.service;

import com.company.coupon.entity.Coupon;
import com.company.coupon.repository.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponServiceUnitTest {

    private static final String CODE = "coupon-code";

    private static final Coupon NULL_ID_COUPON = Coupon.builder()
            .code(CODE)
            .build();

    private static final Coupon NOT_NULL_ID_COUPON = Coupon.builder()
            .id(1L)
            .code(CODE)
            .build();

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponService couponService;

    @Test
    void whenCreateCouponShouldAddNonNullId() {
        when(couponRepository
                .save(any(Coupon.class)))
                .thenReturn(NOT_NULL_ID_COUPON);

        var actual = couponService.create(NULL_ID_COUPON);

        assertSame(NOT_NULL_ID_COUPON, actual);

        assertNull(NULL_ID_COUPON.getId());

        assertNotNull(actual.getId());

        verify(couponRepository)
                .save(NULL_ID_COUPON);
    }

    @Test
    void whenFindByCodeShouldRetrieveCoupon() {
        when(couponRepository
                .findByCode(anyString()))
                .thenReturn(NOT_NULL_ID_COUPON);

        var actual = couponService.findByCode(CODE);

        assertSame(NOT_NULL_ID_COUPON, actual);

        verify(couponRepository)
                .findByCode(anyString());
    }

}