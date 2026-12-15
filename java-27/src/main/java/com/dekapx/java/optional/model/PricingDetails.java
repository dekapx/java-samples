package com.dekapx.java.optional.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class PricingDetails {
    private Price basePrice;
    private Price discountPrice;
}
