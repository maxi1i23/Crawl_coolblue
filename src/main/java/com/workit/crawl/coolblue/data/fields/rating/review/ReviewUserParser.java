package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class ReviewUserParser extends ParserWithCrawlParameters<Element, String> {
    private static final String REVIEW_USER_SELECTOR =
            "ul.webshop-layout-2wxoz9 > li:first-child > p.webshop-layout-1yskdgw";
    private Variant variant;

    public ReviewUserParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        return extractValue(element, REVIEW_USER_SELECTOR);
    }
}
