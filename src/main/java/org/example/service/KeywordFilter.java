package org.example.service;

import java.util.Locale;
import org.example.model.Product;
import org.example.model.ProductQuery;

public class KeywordFilter implements ProductFilter {
    @Override
    public boolean accepts(Product p, ProductQuery q) {
        if (q.keyword() == null) return true;
        String kw = q.keyword().toLowerCase(Locale.ROOT);
        return p.name().toLowerCase(Locale.ROOT).contains(kw)
                || p.description().toLowerCase(Locale.ROOT).contains(kw);
    }
}
