package com.workit.crawl.coolblue.api.jsoup;

import com.fasterxml.jackson.databind.JsonNode;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import static com.workit.crawl.coolblue.api.json.JsonNodeUtils.fromJsonSelector;
import static com.workit.crawl.coolblue.api.jsoup.AttributeExtractor.extractFromAttribute;
import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElement;
import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import static org.apache.commons.lang3.StringUtils.*;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class LazyExtractor {
    private static final String SCRIPT_SELECTOR = "script";

    public static String extractValue(final Element element,
                                      final String selector,
                                      final String attribute,
                                      final boolean isAttributeOptional) {
        final Element selectedElement = selectElement(element, selector);
        final String text = extractFromAttribute(selectedElement, attribute);

        return isBlank(text) && isAttributeOptional ?
                TextExtractor.extractText(selectedElement) :
                text;
    }

    public static String extractValue(final Element element,
                                      final String selector,
                                      final String attribute) {
        return extractValue(element, selector, attribute, false);
    }

    public static String extractValue(final Element element,
                                      final String selector) {
        return extractValue(element, selector, null, true);
    }

    public static String extractValue(final Element element,
                                      final String[] selectors) {
        if (selectors == null)
            return null;

        for (final String selector : selectors){
            final String value = extractValue(element, selector, null, true);
            if (isNotBlank(value)) return value;
        }

        return null;
    }

    public static String extractScript(final Element element,
                                       final String keyword) {
        if (element == null || isBlank(keyword))
            return null;

        final Elements scriptElements = selectElements(element, SCRIPT_SELECTOR);
        if (isEmpty(scriptElements)) return null;

        for (final Element scriptElement : scriptElements) {
            final String data = scriptElement.data();
            if (contains(data, keyword))
                return data;
        }

        return null;
    }

    public static String extractValue(final JsonNode jsonNode,
                                      final String jsonSelector) {
        final JsonNode child = fromJsonSelector(jsonNode, jsonSelector);
        return child != null ?
                child.asText() :
                null;
    }
}
