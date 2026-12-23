package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toBigDecimal;

public final class ReviewRatingParser extends ParserWithCrawlParameters<Element, BigDecimal> {
    private static final String REVIEW_RATING_SELECTOR =
            "div.webshop-layout-ad9l9r strong.webshop-layout-1boklce";

    private Variant variant;

    public ReviewRatingParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public BigDecimal apply(Element element) {
        final String rawReviewRating = extractValue(element, REVIEW_RATING_SELECTOR);
        final BigDecimal rating = toBigDecimal(rawReviewRating);

        if (rating == null || rating.compareTo(BigDecimal.valueOf(5)) <= 0)
            return rating;

        return rating.divide(BigDecimal.valueOf(2), 1, java.math.RoundingMode.HALF_UP);
    }


}
