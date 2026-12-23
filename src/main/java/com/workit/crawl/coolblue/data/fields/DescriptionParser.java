package com.workit.crawl.coolblue.data.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class DescriptionParser extends ParserWithCrawlParameters<Element, String> {
    private static final String DESCRIPTION_SELECTOR = "#collapse-content-product-description-collapse";
    
    private Variant variant;

    public DescriptionParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        return extractValue(element, DESCRIPTION_SELECTOR);
    }
}
