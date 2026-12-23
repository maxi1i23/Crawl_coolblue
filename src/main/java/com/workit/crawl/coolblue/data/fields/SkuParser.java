
package com.workit.crawl.coolblue.data.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import com.workit.crawl.coolblue.api.json.JsonNodeUtils;
import com.fasterxml.jackson.databind.JsonNode;
import org.jsoup.nodes.Element;

public final class SkuParser extends ParserWithCrawlParameters<Element, String> {

    private static final String SKU_SELECTOR = "script[type=\"application/ld+json\"]";

    private Variant variant;

    public SkuParser(final CrawlParameters crawlParameters,
                     final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public String apply(Element element) {

        if (variant != null && variant.getSku() != null)
            return variant.getSku();

        JsonNode jsonNode = JsonNodeUtils.extractDataFromJson(element, "\"sku\"");
        return JsonNodeUtils.extractValue(jsonNode, "sku");
    }
}


