package com.workit.crawl.coolblue.data.fields.product.main.fields;

import com.workit.crawl.coolblue.data.fields.product.common.AbstractGtin13Parser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class Gtin13Parser extends AbstractGtin13Parser {
    private static final String GTIN_13_SELECTOR = "";
    private Variant variant;

    public Gtin13Parser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String extractRawGtin13(Element element) {
        return extractValue(element, GTIN_13_SELECTOR);
    }
}
