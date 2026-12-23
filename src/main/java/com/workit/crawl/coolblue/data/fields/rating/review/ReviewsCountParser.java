package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toBigDecimal;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toLong;

public final class ReviewsCountParser extends ParserWithCrawlParameters<Element, Long> {
    private static final String REVIEWS_COUNT_SELECTOR = "button.webshop-layout-bfw612 span.webshop-layout-u7j0r9";
    
    private Variant variant;

    public ReviewsCountParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public Long apply(Element element) {
        final String rawReviewsCount = extractValue(element, REVIEWS_COUNT_SELECTOR);
        final BigDecimal bigDecimalReviewCount = toBigDecimal(rawReviewsCount);
        return toLong(bigDecimalReviewCount);
    }
}
