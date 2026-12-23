package com.workit.crawl.coolblue.data.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class TitleParser extends ParserWithCrawlParameters<Element,String> { 
    private static final String TITLE_SELECTOR = "h1";
    
    private Variant variant;

    public TitleParser(final CrawlParameters crawlParameters,
                        final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {

        return extractValue(element, TITLE_SELECTOR);
    }
}