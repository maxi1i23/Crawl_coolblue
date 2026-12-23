package com.workit.crawl.coolblue.data.fields.offers.main.fields.availability;

import com.workit.crawl.api.model.function.ItemAvailability;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static org.apache.commons.lang3.StringUtils.containsIgnoreCase;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class AvailabilityParser extends ParserWithCrawlParameters<Element, ItemAvailability> {
    private static final String ITEM_AVAILABILITY_SELECTOR = ".webshop-layout-z0yqqh ";
    
    private Variant variant;

    public AvailabilityParser(final CrawlParameters crawlParameters, 
                                final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public ItemAvailability apply(Element element) {
        final String rawAvailability = extractValue(element, ITEM_AVAILABILITY_SELECTOR);
        return parseItemAvailability(rawAvailability);
    }

    private ItemAvailability parseItemAvailability(final String rawAvailability){
        if (isBlank(rawAvailability))
            return ItemAvailability.OUT_OF_STOCK;

        if (containsIgnoreCase(rawAvailability, "In Stock")
                || containsIgnoreCase(rawAvailability, "Op voorraad")) {
            return ItemAvailability.IN_STOCK;
        }

        return ItemAvailability.OUT_OF_STOCK;
    }
}
