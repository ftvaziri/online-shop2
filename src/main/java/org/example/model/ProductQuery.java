package org.example.model;

import java.math.BigDecimal;


public record ProductQuery(String keyword, CategoryId category, BigDecimal minPrice, BigDecimal maxPrice,
                           ProductSort sort) {
    public ProductQuery {
        if (sort == null) throw new IllegalArgumentException("sort required");
        if (minPrice != null && minPrice.signum() < 0) throw new IllegalArgumentException("min price < 0");
        if (minPrice != null && maxPrice != null && minPrice.compareTo(maxPrice) > 0)
            throw new IllegalArgumentException("min price greater than max price");
        keyword = keyword == null || keyword.isBlank() ? null : keyword.trim();
    }

    public static ProductQuery all() { return new ProductQuery(null, null, null, null, ProductSort.NAME_ASC); }

    public ProductQuery withKeyword(String k) { return new ProductQuery(k, category, minPrice, maxPrice, sort); }
    public ProductQuery withCategory(CategoryId c) { return new ProductQuery(keyword, c, minPrice, maxPrice, sort); }
    public ProductQuery withPriceRange(BigDecimal min, BigDecimal max) {
        return new ProductQuery(keyword, category, min, max, sort);
    }
    public ProductQuery withSort(ProductSort s) { return new ProductQuery(keyword, category, minPrice, maxPrice, s); }
}
