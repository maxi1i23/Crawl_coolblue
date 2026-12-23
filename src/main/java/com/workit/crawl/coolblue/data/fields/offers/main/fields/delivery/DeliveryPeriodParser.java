package com.workit.crawl.coolblue.data.fields.offers.main.fields.delivery;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.joda.time.Period;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class DeliveryPeriodParser extends ParserWithCrawlParameters<Element, Period> {
    private static final String DELIVERY_SELECTOR = "";
    
    private Variant variant;

    public DeliveryPeriodParser(final CrawlParameters crawlParameters, 
                                final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Period apply(Element element) {
        final String rawDelivery = extractValue(element, DELIVERY_SELECTOR);
        return parseDeliveryPeriod(rawDelivery);
    }

    private Period parseDeliveryPeriod(final String rawDelivery) {
        if (isBlank(rawDelivery))
            throw new RuntimeException("Raw delivery period is blank");
        //TODO
        throw new RuntimeException("Unable to parse raw delivery period [" + rawDelivery + "]");
    }
}