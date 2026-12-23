package com.workit.crawl.coolblue.data.fields.offers.main.fields.delivery;

import com.workit.crawl.api.model.price.PriceSpecification;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.data.fields.offers.common.PriceUtils.toPriceSpecification;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class DeliveryPriceParser extends ParserWithCrawlParameters<Element, PriceSpecification> {
    private static final String DELIVERY_PRICE_SELECTOR = "";
    
    private Variant variant;

    public DeliveryPriceParser(final CrawlParameters crawlParameters, 
                                final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public PriceSpecification apply(Element element) {
        final String rawDeliveryPrice = extractValue(element, DELIVERY_PRICE_SELECTOR);
        final BigDecimal deliveryPrice = parseDeliveryPrice(rawDeliveryPrice);
        return toPriceSpecification(deliveryPrice, crawlParameters.getDefaultCurrency());
    }

    private BigDecimal parseDeliveryPrice(final String rawDeliveryPrice){
//        if (isBlank(rawDeliveryPrice))
//            throw new RuntimeException("Raw delivery price is blank");
//        throw new RuntimeException("Unable to parse raw delivery price [" + rawDeliveryPrice + "]");
        return BigDecimal.ZERO;
    }
}
