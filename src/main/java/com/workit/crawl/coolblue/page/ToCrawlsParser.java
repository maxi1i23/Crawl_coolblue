package com.workit.crawl.coolblue.page;

import com.workit.crawl.api.model.discovery.DiscoveryLinkToCrawl;
import com.workit.crawl.api.model.discovery.OfferLinkToCrawl;
import com.workit.crawl.api.model.discovery.SiteMapLinkToCrawl;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.parsing.api.java8.common.Parser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.workit.crawl.coolblue.api.jsoup.AttributeExtractor.URL_ATTRIBUTE;
import static com.workit.crawl.coolblue.api.jsoup.AttributeExtractor.extractFromAttribute;
import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import static java.util.stream.Collectors.toList;
import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class ToCrawlsParser implements Parser<List<ToCrawl>> {
    private String selector;
    private String attribute;
    private CrawlParameters crawlParameters;
    private Class type;

    public ToCrawlsParser(final String selector,
                          final String attribute,
                          final Class type,
                          final CrawlParameters crawlParameters) {
        this.selector = selector;
        this.attribute = attribute;
        this.crawlParameters = crawlParameters;
        this.type = type;
    }

    @Override
    public List<ToCrawl> apply(Element element) {
        final Elements elements = selectElements(element, selector);

        return isEmpty(elements) ?
                null :
                extractToCrawls(elements);
    }

    private List<ToCrawl> extractToCrawls(final Elements elements) {
        return elements
                .stream()
                .map(this::extractUrl)
                .map(this::toCrawl)
                .filter(Objects::nonNull)
                .collect(toList());
    }

    private String extractUrl(final Element element) {
        final String url = extractFromAttribute(element, attribute);
        return crawlParameters.getAbsoluteUrlBuilder().build(url);
    }

    private ToCrawl toCrawl(final String url) {
        if (isBlank(url))
            return null;

        if (type == OfferLinkToCrawl.class)
            return new OfferLinkToCrawl(url);

        if (type == DiscoveryLinkToCrawl.class)
            return new DiscoveryLinkToCrawl(url);

        if (type == SiteMapLinkToCrawl.class)
            return new SiteMapLinkToCrawl(url);

        throw new RuntimeException(new Exception("Type ToCrawl not recognized [" + type + "]"));
    }

    public static List<ToCrawl> extractToCrawls(final Element element,
                                                final String selector,
                                                final Class type,
                                                final CrawlParameters crawlParameters) {
        return new ToCrawlsParser(selector, URL_ATTRIBUTE, type, crawlParameters)
                .apply(element);
    }

    @SafeVarargs
    public static List<ToCrawl> mergeToCrawls(final List<ToCrawl>... fullToCrawls) {
        if (fullToCrawls == null) return null;

        final List<ToCrawl> mergedToCrawls = new ArrayList<>();

        for (final List<ToCrawl> toCrawls : fullToCrawls)
            if (!isEmpty(toCrawls))
                mergedToCrawls.addAll(toCrawls);

        return mergedToCrawls;
    }
}
