package com.workit.crawl.coolblue.page;

import com.workit.crawl.api.model.discovery.DiscoveryLinkToCrawl;
import com.workit.crawl.api.model.discovery.SiteMapLinkToCrawl;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import java.util.List;

import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.hasElements;
import static com.workit.crawl.coolblue.page.ToCrawlsParser.extractToCrawls;
import static com.workit.crawl.coolblue.page.ToCrawlsParser.mergeToCrawls;

public final class HomePageParser implements PageParser<Element, ToCrawl> {
    private static final String HOME_PAGE_IDENTIFIER_SELECTOR = "#main-content";
    private static final String HOME_PAGE_URL_PATTERN =
            "https?://(www\\.)?coolblue\\.nl/?(\\?.*)?";
    private static final String CATEGORY_URL_SELECTOR = "header nav ul li a[href]";
    private static final String LISTING_URL_SELECTOR =
            "a.webshop-layout-ahzhkt[href]";

    private final CrawlParameters crawlParameters;
    private final boolean isSiteMap;

    public HomePageParser(final CrawlParameters crawlParameters,
                          final boolean isSiteMap) {
        this.crawlParameters = crawlParameters;
        this.isSiteMap = isSiteMap;
    }

    @Override

    public boolean isValidPage(Element element) {
        return crawlParameters.getTarget().getUrl().matches(HOME_PAGE_URL_PATTERN)
                && hasElements(element, HOME_PAGE_IDENTIFIER_SELECTOR);
    }

    @Override
    public List<ToCrawl> parse(Element element) {
        final Class toCrawlType = isSiteMap ?
                SiteMapLinkToCrawl.class :
                DiscoveryLinkToCrawl.class;

        final List<ToCrawl> categoryToCrawls = extractToCrawls(element, CATEGORY_URL_SELECTOR, toCrawlType, crawlParameters);
        final List<ToCrawl> listingToCrawls = extractToCrawls(element, LISTING_URL_SELECTOR, toCrawlType, crawlParameters);

        return mergeToCrawls(categoryToCrawls, listingToCrawls); 
    }
}
