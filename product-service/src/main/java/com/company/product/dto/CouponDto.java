package com.company.product.dto;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CouponDto {

    private Long id;

    private String code;

    private BigDecimal discount;

    private String expDate;

}
