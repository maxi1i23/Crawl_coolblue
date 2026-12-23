package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class ReviewBodyParser extends ParserWithCrawlParameters<Element, String> {
    private static final String REVIEW_BODY_SELECTOR =
            "div[id^=collapse-content-review-text-]";
    private Variant variant;

    public ReviewBodyParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        final String rawBody = extractValue(element, REVIEW_BODY_SELECTOR);
        return truncateReviewBody(rawBody);
    }

    private String truncateReviewBody(String rawBody) {
        if (isBlank(rawBody))
            return null;

        if (rawBody.length() <= 255)
            return rawBody;

        rawBody = rawBody.substring(0, 255);
        final int positionLastSpace = rawBody.lastIndexOf(" ");

        return positionLastSpace == -1 ?
                rawBody :
                rawBody.substring(0, positionLastSpace);
    }
}
