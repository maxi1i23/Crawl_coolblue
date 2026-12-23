
package com.workit.crawl.coolblue.data.fields.breadcrumb;

import com.workit.crawl.api.model.offer.BreadCrumb;
import com.workit.crawl.parsing.api.java8.model.offer.breadcrumbs.BreadCrumbsParsingTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.jsoup.nodes.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.util.CollectionUtils.isEmpty;

public abstract class AbstractListBreadcrumb
        extends ParserWithCrawlParameters<Element, BreadCrumb> {

    public AbstractListBreadcrumb(final CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public BreadCrumb apply(final Element element) {
        final List<NameValuePair> breadcrumbs = extractBreadcrumbs(element);
        if (isEmpty(breadcrumbs)) {
            return null;
        }

        final List<NameValuePair> filteredBreadcrumbs = breadcrumbs.stream()
                .filter(breadcrumb ->
                        !"Accueil".equalsIgnoreCase(breadcrumb.getName()))
                .collect(Collectors.toList());

        if (isEmpty(filteredBreadcrumbs)) {
            return null;
        }

        final List<NameValuePair> normalizedBreadcrumbs = new ArrayList<>();
        for (int i = 0; i < filteredBreadcrumbs.size(); i++) {
            final NameValuePair breadcrumb = filteredBreadcrumbs.get(i);
            final String url = (i == filteredBreadcrumbs.size() - 1)
                    ? breadcrumb.getValue()
                    : null;

            normalizedBreadcrumbs.add(
                    new BasicNameValuePair(
                            breadcrumb.getName(),
                            url
                    )
            );
        }

        return parseBreadcrumb(normalizedBreadcrumbs);
    }

    private BreadCrumb parseBreadcrumb(final List<NameValuePair> breadcrumbs) {
        return BreadCrumbsParsingTemplate
                .<NameValuePair>findBreadCrumb()
                .withNameParser(NameValuePair::getName)
                .withUrlParser(NameValuePair::getValue)
                .apply(breadcrumbs);
    }
    public abstract List<NameValuePair> extractBreadcrumbs(final Element element);
}
