package com.workit.crawl.coolblue.data.fields.product.main.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class MpnParser extends ParserWithCrawlParameters<Element, String> {
    private static final String MPN_SELECTOR = "";
    
    private Variant variant;

    public MpnParser(final CrawlParameters crawlParameters, 
                    final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        final String rawMpn = extractValue(element, MPN_SELECTOR);
        return cleanRawMpn(rawMpn);
    }

    private String cleanRawMpn(final String rawMpn){
        if (isBlank(rawMpn)) return null;

        //TODO to complete

        return null;
    }
}
