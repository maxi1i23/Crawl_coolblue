package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class ReviewUrlParser extends ParserWithCrawlParameters<Element, String> {
    private static final String REVIEW_URL_SELECTOR = "";
    private static final String REVIEW_URL_ATTRIBUTE = "href";
    
    private Variant variant;

    public ReviewUrlParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        return null;
//        final String url = extractValue(element, REVIEW_URL_SELECTOR, REVIEW_URL_ATTRIBUTE);
//        return crawlParameters.getAbsoluteUrlBuilder().build(url);
    }
}