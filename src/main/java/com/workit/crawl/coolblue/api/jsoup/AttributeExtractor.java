package com.workit.crawl.coolblue.api.jsoup;

import org.jsoup.nodes.Element;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class AttributeExtractor {
    public static final String URL_ATTRIBUTE = "href";
    public static final String IMG_ATTRIBUTE = "src";

    public static String extractFromUrlAttribute(final Element element) {
        return extractFromAttribute(element, URL_ATTRIBUTE);
    }

    public static String extractFromImageAttribute(final Element element) {
        return extractFromAttribute(element, IMG_ATTRIBUTE);
    }

    public static String extractFromAttribute(final Element element,
                                              final String attribute) {
        return element == null || isBlank(attribute) ?
                null :
                element.attr(attribute);
    }
}
