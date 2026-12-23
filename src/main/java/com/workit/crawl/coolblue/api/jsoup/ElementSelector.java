package com.workit.crawl.coolblue.api.jsoup;

import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class ElementSelector {

    public static Elements selectElements(final Element root,
                                          final String selector){
        return root == null || isBlank(selector) ?
                null :
                root.select(selector);
    }

    public static Element selectElement(final Element root,
                                        final String selector) {
        if (root == null || isBlank(selector)) {
            return null;
        }

        final Elements children = root.select(selector);
        return children == null || children.size() == 0 ?
                null :
                children.first();
    }

    public static boolean hasElements(final Element root,
                                      final String selector) {
        return selectElement(root, selector) != null;
    }
}

