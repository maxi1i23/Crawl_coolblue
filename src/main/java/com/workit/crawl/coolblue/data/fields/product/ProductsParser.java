package com.workit.crawl.coolblue.data.fields.product;

import com.workit.crawl.api.model.offer.TypeAndQuantity;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.product.main.MainProductParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class ProductsParser extends ParserWithCrawlParameters<Element, Set<TypeAndQuantity>> {
    
    private Variant variant;

    public ProductsParser(CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Set<TypeAndQuantity> apply(final Element element) {
        final Set<TypeAndQuantity> products = newHashSet();

        final TypeAndQuantity mainProduct = new MainProductParser(crawlParameters, variant)
                .apply(element);

        products.add(mainProduct);

        return products;
    }
}
