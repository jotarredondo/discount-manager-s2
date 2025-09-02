package com.duoc.service.pricing;

import com.duoc.model.Product;

public class BasePrice implements Component {
    @Override
    public int priceOf(Product product) {
        return product.getPrice();
    }
}
