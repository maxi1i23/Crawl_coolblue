package com.workit.crawl.coolblue.data.fields.product.main.fields;

import org.jsoup.nodes.Element;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class ImageParser extends ParserWithCrawlParameters<Element, String> {
    private static final String IMAGE_SELECTOR = "";
    
    private Variant variant;

    public ImageParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {
        final String image = extractValue(element, IMAGE_SELECTOR);
        return crawlParameters.getAbsoluteUrlBuilder().build(image);
    }
}
