package com.workit.crawl.coolblue.data.fields.product.main.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class SkuParser extends ParserWithCrawlParameters<Element, String> {
    private static final String SKU_SELECTOR = "";
    
    private Variant variant;

    public SkuParser(CrawlParameters crawlParameters, 
                    final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        return extractValue(element, SKU_SELECTOR);
    }
}
