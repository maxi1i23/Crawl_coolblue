package com.workit.crawl.coolblue.page;

import com.workit.crawl.api.model.offer.OfferSpecification;
import com.workit.crawl.coolblue.data.OfferSpecificationsParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import java.util.List;

import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.hasElements;

public final class OfferPageParser implements PageParser<Element, OfferSpecification> {
    private static final String OFFER_PAGE_IDENTIFIER_SELECTOR = ".webshop-layout-awgckc";

    private final CrawlParameters crawlParameters;

    public OfferPageParser(final CrawlParameters crawlParameters) {
        this.crawlParameters = crawlParameters;
    }

    @Override
    public boolean isValidPage(Element element) {
        return hasElements(element, OFFER_PAGE_IDENTIFIER_SELECTOR);
    }

    @Override
    public List<OfferSpecification> parse(Element element) {
        return new OfferSpecificationsParser(crawlParameters)
                .apply(element);
    }
}
