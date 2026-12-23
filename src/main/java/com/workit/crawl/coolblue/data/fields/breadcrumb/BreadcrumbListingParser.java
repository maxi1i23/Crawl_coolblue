package com.workit.crawl.coolblue.data.fields.breadcrumb;

import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.List;

import static com.workit.crawl.coolblue.api.jsoup.AttributeExtractor.extractFromAttribute;
import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import static com.workit.crawl.coolblue.api.jsoup.TextExtractor.extractText;
import static java.util.stream.Collectors.toList;
import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class BreadcrumbListingParser extends AbstractListBreadcrumb {
    private static final String BREADCRUMB_SELECTOR = "nav[aria-label*=breadcrumb] a[href], "
            + "nav[aria-label*=kruimel] a[href]";
//            "ul.webshop-layout-1w7ji8j a";

    private static final String BREADCRUMB_URL_ATTRIBUTE = "href";

    public BreadcrumbListingParser(final CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public List<NameValuePair> extractBreadcrumbs(final Element element) {
        final Elements breadcrumbElements = selectElements(element, BREADCRUMB_SELECTOR);

        return isEmpty(breadcrumbElements) ?
                null :
                parseBreadcrumbs(breadcrumbElements);
    }

    private List<NameValuePair> parseBreadcrumbs(final Elements breadcrumbElements) {
        return breadcrumbElements
                .stream()
                .map(this::parseBreadcrumb)
                .filter(this::isValidBreadcrumb)
                .distinct()
                .collect(toList());
    }

    private NameValuePair parseBreadcrumb(final Element element) {
        final String name = extractText(element);
        if (isBlank(name)) return null;

        final String url = extractFromAttribute(element, BREADCRUMB_URL_ATTRIBUTE);
        return new BasicNameValuePair(name, crawlParameters.getAbsoluteUrlBuilder().build(url));
    }

    private boolean isValidBreadcrumb(final NameValuePair breadcrumb) {
        if (breadcrumb == null)
            return false;
        return true;
    }
}
