package com.workit.crawl.coolblue.data.fields.rating.rating;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toBigDecimal;

public final class RatingValueParser extends ParserWithCrawlParameters<Element, BigDecimal> {
    private static final String RATING_VALUE_SELECTOR =
            "div.webshop-layout-kw5wxe"
                    + " div.webshop-layout-ad9l9r"
                    + " strong.webshop-layout-1boklce:first-child";

    private Variant variant;

    public RatingValueParser(final CrawlParameters crawlParameters,
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public BigDecimal apply(Element element) {
        final Element reviewContainer =
                element.select("div.webshop-layout-kw5wxe").first();

        if (reviewContainer == null) {
            return null;
        }

        final String rawRatingValue = extractValue(
                reviewContainer.parent(),
                "div.webshop-layout-ad9l9r strong.webshop-layout-1boklce:first-child"
        );
        final BigDecimal rating = toBigDecimal(rawRatingValue);

        if (rating == null || rating.compareTo(BigDecimal.valueOf(5)) <= 0)
            return rating;
        return toBigDecimal(rawRatingValue);


    }
}
