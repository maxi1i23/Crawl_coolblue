package com.workit.crawl.coolblue.data.fields.offers.main.fields.price;

import com.workit.crawl.api.model.price.Price;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static com.workit.crawl.coolblue.common.BigDecimalUtils.toBigDecimal;
import static com.workit.crawl.coolblue.data.fields.offers.common.PriceUtils.toPrice;

public final class PriceParser extends ParserWithCrawlParameters<Element, Price> {
    private static final String PRICE_SELECTOR = "p.webshop-layout-dm6iwq > span.webshop-layout-1070vyg";
    
    private Variant variant;

    public PriceParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Price apply(Element element) {
        final BigDecimal price = parsePrice(element);
        return toPrice(price, crawlParameters.getDefaultCurrency());
    }

    private BigDecimal parsePrice(final Element element){

        if (variant != null && variant.getPrice() != null)
            return toBigDecimal(variant.getPrice());

        final String rawPrice = extractValue(element, PRICE_SELECTOR);
        return toBigDecimal(rawPrice);
    }
}
