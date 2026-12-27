package com.company.coupon.service;

import com.company.coupon.entity.Coupon;
import com.company.coupon.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    public Coupon create(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    public Coupon findByCode(String code) {
        return couponRepository.findByCode(code);
    }

}
