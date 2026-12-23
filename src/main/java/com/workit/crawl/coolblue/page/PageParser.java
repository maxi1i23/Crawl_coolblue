package com.workit.crawl.coolblue.page;

import java.util.List;

public interface PageParser<X, Y> {
    boolean isValidPage(X x);

    List<Y> parse(X x);

    static <X, Y> List<Y> applyFirstMatchedParser(final List<PageParser<X, Y>> pageParsers, final X x) {
        for (final PageParser<X, Y> pageParser : pageParsers) {
            if (pageParser.isValidPage(x))
                return pageParser.parse(x);
        }

        return null;
    }
}
