package com.workit.crawl.coolblue.data.fields.product.common;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import static org.apache.commons.lang3.StringUtils.isNumeric;
import static org.apache.commons.lang3.StringUtils.leftPad;

public abstract class AbstractGtin13Parser extends ParserWithCrawlParameters<Element, String> {

    public AbstractGtin13Parser(CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public String apply(final Element element){
        final String rawGtin13 = extractRawGtin13(element);
        return cleanGtin13(rawGtin13);
    }

    public abstract String extractRawGtin13(final Element element);

    private String cleanGtin13(final String gtin13){
        return !isNumeric(gtin13) || gtin13.length() < 11 || gtin13.length() > 13 ?
                null :
                leftPad(gtin13, 13, '0');
    }
}
