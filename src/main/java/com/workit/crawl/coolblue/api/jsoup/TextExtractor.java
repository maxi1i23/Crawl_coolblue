package com.workit.crawl.coolblue.api.jsoup;

import org.jsoup.nodes.Element;

public final class TextExtractor {

    public static String extractText(final Element element) {
        return element == null ? null : element.text();
    }

    public static String extractOwnText(final Element element) {
        return element == null ? null : element.ownText();
    }

    public static String extractHtml(final Element element) {
        return element == null ? null : element.html();
    }
}
