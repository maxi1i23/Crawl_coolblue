package com.workit.crawl.coolblue.data.fields.offers.main.fields;

import com.workit.crawl.api.model.function.Party;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static com.workit.crawl.api.model.function.BusinessFunction.DISPATCHER;
import static com.workit.crawl.api.model.function.BusinessFunction.SELLER;
import static com.workit.crawl.api.model.organization.Organization.SITE;

public final class PartiesParser extends ParserWithCrawlParameters<Element, Set<Party>> {
    private Variant variant;

    public PartiesParser(CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public Set<Party> apply(Element element) {
        //TODO
        final Party seller = new Party().withOrganization(SITE).withBusinessFunction(SELLER);
        final Party dispatcher = new Party().withOrganization(SITE).withBusinessFunction(DISPATCHER);
        return newHashSet(seller, dispatcher);
    }
}
