package com.workit.crawl.coolblue.data.fields.variant;

import com.workit.crawl.api.model.discovery.OfferLinkToCrawl;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.page.ToCrawlsParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import java.util.List;

public final class VariantToCrawlsParser
        extends ParserWithCrawlParameters<Element, List<ToCrawl>> {

    private static final String VARIANT_URL_SELECTOR =
            "fieldset:has(legend:matchesOwn((?i)opslagcapaciteit)) a[href]";

    private static final String VARIANT_URL_ATTRIBUTE = "href";

    public VariantToCrawlsParser(
            final CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public List<ToCrawl> apply(Element element) {
        return new ToCrawlsParser(
                VARIANT_URL_SELECTOR,
                VARIANT_URL_ATTRIBUTE,
                OfferLinkToCrawl.class,
                crawlParameters
        ).apply(element);
    }
}