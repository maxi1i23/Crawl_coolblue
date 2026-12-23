package com.workit.crawl.coolblue.data.fields.rating.rating;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toBigDecimal;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toLong;

public final class RatingsCountParser extends ParserWithCrawlParameters<Element, Long> {
    private static final String RATINGS_COUNT_SELECTOR =  "button.webshop-layout-bfw612 div.webshop-layout-ad9l9r > div:nth-child(3) > span.webshop-layout-u7j0r0";
    
    private Variant variant;

    public RatingsCountParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Long apply(Element element) {
        final String rawRatingsCount = extractValue(element, RATINGS_COUNT_SELECTOR);
        final BigDecimal bigDecimalRatingsCount = toBigDecimal(rawRatingsCount);
        return toLong(bigDecimalRatingsCount);
    }
}
