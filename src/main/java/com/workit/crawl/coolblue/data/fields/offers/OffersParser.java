package com.workit.crawl.coolblue.data.fields.offers;

import com.workit.crawl.api.model.offer.Offer;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.offers.main.MainOfferParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;


import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class OffersParser extends ParserWithCrawlParameters<Element, Set<Offer>> {
    private Variant variant;

    public OffersParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Set<Offer> apply(final Element element) {
        final Set<Offer> offers = newHashSet();

        final Offer mainOffer = new MainOfferParser(crawlParameters, variant)
                .apply(element);

        if (mainOffer != null)
            offers.add(mainOffer);


        return offers;
    }
}
