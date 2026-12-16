package com.dekapx.java.optional;

import com.dekapx.java.optional.model.Price;
import com.dekapx.java.optional.model.PricingDetails;
import com.dekapx.java.optional.model.Product;

import java.util.Optional;

public class OptionalConditionalDemo {
    static void main() {
        double price = Optional.ofNullable(buildProductWithDiscountPrice())
                .map(Product::getPricingDetails)
                .map(o -> getPrice(o))
                .map(Price::getAmount)
                .orElse(0.0);
        IO.println("Price: " + price);
    }

    private static Price getPrice(PricingDetails pricingDetails) {
        return Optional.ofNullable(pricingDetails)
                .map(PricingDetails::getDiscountPrice)
                .filter(discountPrice -> discountPrice.getAmount() > 0)
                .orElseGet(() -> pricingDetails.getBasePrice());
    }

    private static Product buildEmptyProduct() {
        return Product.builder()
                .id(1L)
                .name("Product 1")
                .build();
    }

    private static Product buildProductWithDiscountPrice() {
        return Product.builder()
                .id(1L)
                .name("Product 1")
                .pricingDetails(PricingDetails.builder()
                        .basePrice(Price.builder().amount(100.0).build())
                        .discountPrice(Price.builder().amount(80.0).build())
                        .build())
                .build();
    }

    private static Product buildProductWithoutDiscountPrice() {
        return Product.builder()
                .id(1L)
                .name("Product 1")
                .pricingDetails(PricingDetails.builder()
                        .basePrice(Price.builder().amount(100.0).build())
                        .build())
                .build();
    }


}
