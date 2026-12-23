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

public final class CategoryPageParser implements PageParser<Element, ToCrawl> {
    private static final String CATEGORY_PAGE_IDENTIFIER_SELECTOR = "main div.webshop-layout-v5a8ck";

    private static final String OTHER_CATEGORY_URL_SELECTOR = "";
    private static final String LISTING_URL_SELECTOR = "main div.webshop-layout-v5a8ck a[href]:not([href*=#])";

    private final CrawlParameters crawlParameters;
    private final boolean isSiteMap;

    public CategoryPageParser(final CrawlParameters crawlParameters,
                              final boolean isSiteMap) {
        this.crawlParameters = crawlParameters;
        this.isSiteMap = isSiteMap;
    }

    @Override
    public boolean isValidPage(Element element) {
        return hasElements(element, CATEGORY_PAGE_IDENTIFIER_SELECTOR);
    }

    @Override
    public List<ToCrawl> parse(Element element) {
        final Class toCrawlType = isSiteMap ?
                SiteMapLinkToCrawl.class :
                DiscoveryLinkToCrawl.class;

        final List<ToCrawl> otherCategoryToCrawls = extractToCrawls(element, OTHER_CATEGORY_URL_SELECTOR, toCrawlType, crawlParameters);
        final List<ToCrawl> listingToCrawls =  extractToCrawls(element, LISTING_URL_SELECTOR, toCrawlType, crawlParameters);

        return mergeToCrawls(otherCategoryToCrawls, listingToCrawls);
    }
}