package com.workit.crawl.coolblue.data.fields.offers.main.fields.delivery;

import com.workit.crawl.api.model.services.DeliveryLocation;
import com.workit.crawl.api.model.services.DeliveryService;
import com.workit.crawl.parsing.api.java8.model.offer.services.delivery.DeliveryServiceParserTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;

public final class DeliveryServiceParser extends ParserWithCrawlParameters<Element, Set<DeliveryService>> {
    private Variant variant;

    public DeliveryServiceParser(final CrawlParameters crawlParameters, 
                                final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Set<DeliveryService> apply(final Element element) {
        final DeliveryService deliveryService = extractDeliveryService(element);
        return newHashSet(deliveryService);
    }

    private DeliveryService extractDeliveryService(final Element element) {
        return DeliveryServiceParserTemplate
                .<Element>findDeliveryService()
                .withLocationParser(input -> DeliveryLocation.HOME)//TODO
                .withPeriodParser(new DeliveryPeriodParser(crawlParameters, variant))
                .withPriceSpecificationParser(new DeliveryPriceParser(crawlParameters, variant))
                .apply(element);
    }
}