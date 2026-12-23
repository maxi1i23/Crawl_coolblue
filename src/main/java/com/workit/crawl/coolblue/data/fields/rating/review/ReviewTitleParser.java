package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class ReviewTitleParser extends ParserWithCrawlParameters<Element, String> {
    private static final String REVIEW_TITLE_SELECTOR =  "h4.webshop-layout-153j4aa";
    
    private Variant variant;

    public ReviewTitleParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        return extractValue(element, REVIEW_TITLE_SELECTOR);
    }
}
