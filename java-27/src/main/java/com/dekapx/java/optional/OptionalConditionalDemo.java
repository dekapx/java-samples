package com.dekapx.java.optional;

import com.dekapx.java.optional.model.Price;
import com.dekapx.java.optional.model.PricingDetails;
import com.dekapx.java.optional.model.Product;

import java.util.Optional;
import java.util.function.Function;

public class OptionalConditionalDemo {
    static void main() {
        double discountPrice = Optional.ofNullable(buildProductWithDiscountPrice())
                .map(Product::getPricingDetails)
                .map(o -> getPrice(o))
                .map(Price::getAmount)
                .get();
        IO.println("Discount Price: " + discountPrice);

        double basePrice = Optional.ofNullable(buildProductWithBasePrice())
                .map(Product::getPricingDetails)
                .map(o -> getPrice(o))
                .map(Price::getAmount)
                .get();
        IO.println("Base Price: " + basePrice);

        Product product = buildProductWithDiscountPrice();
        double amount = Optional.ofNullable(product)
                .map(Product::getPricingDetails)
                .map(priceExtractor)
                .map(Price::getAmount)
                .orElse(0.0);
        IO.println("Amount: " + amount);
    }

    private static Function<PricingDetails, Price> priceExtractor =
            pd -> pd.getDiscountPrice() != null
                    ? pd.getDiscountPrice()
                    : pd.getBasePrice();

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

    private static Product buildProductWithBasePrice() {
        return Product.builder()
                .id(1L)
                .name("Product 1")
                .pricingDetails(PricingDetails.builder()
                        .basePrice(Price.builder().amount(100.0).build())
                        .build())
                .build();
    }


}
