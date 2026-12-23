package com.workit.crawl.coolblue.data.fields.product.main.fields;

import com.workit.crawl.coolblue.data.fields.product.common.AbstractBrandParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class BrandParser extends AbstractBrandParser {
    private static final String BRAND_SELECTOR = ".webshop-layout-1a3nxnj li:nth-child(3)";
    
    private Variant variant;

    public BrandParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String extractRawBrand(Element element) {
        return extractValue(element, BRAND_SELECTOR);
    }
}