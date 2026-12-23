package com.workit.crawl.coolblue.data.fields.offers.main.fields.availability;

import com.workit.crawl.api.model.function.ItemAvailability;
import com.workit.crawl.api.model.offer.ItemAvailabilityChannel;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static com.workit.crawl.api.model.function.ItemAvailability.IN_STOCK;
import static com.workit.crawl.api.model.offer.ItemAvailabilityChannel.ONLINE;

public final class AvailabilityChannelParser extends ParserWithCrawlParameters<Element, Set<ItemAvailabilityChannel>> {
    private Variant variant;

    public AvailabilityChannelParser(CrawlParameters crawlParameters, 
                                    final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Set<ItemAvailabilityChannel> apply(Element element) {
        final ItemAvailability availability = new AvailabilityParser(crawlParameters, variant).apply(element);
        return availability == IN_STOCK ? newHashSet(ONLINE) : null;
    }
}