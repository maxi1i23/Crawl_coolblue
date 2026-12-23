package com.workit.crawl.coolblue.data.fields.offers.main.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class UrlParser extends ParserWithCrawlParameters<Element, String> {
    private static final String URL_SELECTOR = "";
    private static final String URL_ATTRIBUTE = "href";
    
    private Variant variant;

    public UrlParser(final CrawlParameters crawlParameters, 
                    final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        final String url = extractValue(element, URL_SELECTOR, URL_ATTRIBUTE);
        return crawlParameters.getAbsoluteUrlBuilder().build(url);
    }
}
