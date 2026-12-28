package com.company.product.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${COUPON_SERVICE_PORT}")
    private String couponServicePort;

    @Value("${coupon.service.url}")
    private String couponServiceUrl;

    @Bean
    RestClient restClient() {
        return RestClient.builder()
                .baseUrl(couponServiceUrl + ":" + couponServicePort)
                .build();
    }

}
