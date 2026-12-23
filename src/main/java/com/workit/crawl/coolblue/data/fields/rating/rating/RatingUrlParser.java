package com.workit.crawl.coolblue.data.fields.rating.rating;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class RatingUrlParser extends ParserWithCrawlParameters<Element, String> {
    private static final String RATING_URL_SELECTOR = "a.primaryOrangeButtonShadow";
    private static final String RATING_URL_ATTRIBUTE = "href";
    private Variant variant;

    public RatingUrlParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        final String ratingUrl = extractValue(element, RATING_URL_SELECTOR, RATING_URL_ATTRIBUTE);
        if (ratingUrl == null || ratingUrl.trim().isEmpty()) {
            return null;
        }
        if (ratingUrl.toLowerCase().contains("kiyoh.com")) {
            return null;
        }
        return crawlParameters.getAbsoluteUrlBuilder().build(ratingUrl);
    }
}
