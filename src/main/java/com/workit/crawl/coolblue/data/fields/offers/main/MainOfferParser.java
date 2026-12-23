package com.workit.crawl.coolblue.data.fields.offers.main;

import com.workit.crawl.api.model.offer.Offer;
import com.workit.crawl.parsing.api.java8.model.offer.OfferParserTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.PartiesParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.SkuParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.UrlParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.availability.AvailabilityChannelParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.availability.AvailabilityParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.delivery.DeliveryServiceParser;
import com.workit.crawl.coolblue.data.fields.offers.main.fields.price.PriceParser;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

public final class MainOfferParser extends ParserWithCrawlParameters<Element, Offer> {
    private Variant variant;

    public MainOfferParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public Offer apply(Element element) {
        return OfferParserTemplate
                .<Element>findOffer()
                .withUrlParser(new UrlParser(crawlParameters, variant))
                .withSkuParser(new SkuParser(crawlParameters, variant))
                .withAvailabilityParser(new AvailabilityParser(crawlParameters, variant))
                .withAvailabilityChannelParser(new AvailabilityChannelParser(crawlParameters, variant))
                .withPriceParser(new PriceParser(crawlParameters, variant))
                .withDeliveryServiceParser(new DeliveryServiceParser(crawlParameters, variant))
                .withPartyParsingFunction(new PartiesParser(crawlParameters, variant))
                .apply(element);
    }
}
