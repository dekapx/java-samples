package com.dekapx.java.optional.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private PricingDetails pricingDetails;
}
