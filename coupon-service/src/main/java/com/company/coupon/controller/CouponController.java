package com.company.coupon.controller;

import com.company.coupon.entity.Coupon;
import com.company.coupon.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/coupons")
@RestController
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping
    Coupon create(@RequestBody Coupon coupon) {
        return couponService.create(coupon);
    }

    @GetMapping(params = "code")
    Coupon findByCode(@RequestParam String code) {
        return couponService.findByCode(code);
    }

}
