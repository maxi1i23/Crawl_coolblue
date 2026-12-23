
package com.workit.crawl.coolblue.page;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.workit.crawl.api.model.discovery.DiscoveryLinkToCrawl;
import com.workit.crawl.api.model.discovery.OfferLinkToCrawl;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import com.workit.crawl.api.model.offer.BreadCrumb;
import com.workit.crawl.coolblue.data.fields.breadcrumb.BreadcrumbListingParser;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.hasElements;
import static com.workit.crawl.coolblue.page.ToCrawlsParser.extractToCrawls;
import static com.workit.crawl.coolblue.page.ToCrawlsParser.mergeToCrawls;

public final class ListingPageParser implements PageParser<Element, ToCrawl> {

    private static final String LISTING_PAGE_IDENTIFIER_SELECTOR ="div.product-card";

    private static final String OFFER_URL_SELECTOR ="div.product-card a[href*=/product/]";

    private static final String NEXT_LISTING_URL_SELECTOR ="a[rel=next][href]";

    private static final String SCRIPT_SELECTOR = "script";

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final Pattern PRODUCT_URL_PATTERN = Pattern.compile("(?:https?://[^\\s\"'<>]+)?(/product/[0-9]+/[A-Za-z0-9._~%-]+)");

    private final CrawlParameters crawlParameters;
    private final boolean isSiteMap;
    private final BreadcrumbListingParser breadcrumbListingParser;

    public ListingPageParser(
            final CrawlParameters crawlParameters,
            final boolean isSiteMap) {

        this.crawlParameters = crawlParameters;
        this.isSiteMap = isSiteMap;

        this.breadcrumbListingParser =
                new BreadcrumbListingParser(crawlParameters);
    }

    @Override
    public boolean isValidPage(final Element element) {
        return !isSiteMap
                && hasElements(element, LISTING_PAGE_IDENTIFIER_SELECTOR);
    }

    @Override
    public List<ToCrawl> parse(final Element element) {

        final BreadCrumb listingBreadcrumb =
                extractListingBreadcrumb(element);

        final List<ToCrawl> offerToCrawls = extractOfferFromListing(element, listingBreadcrumb);

        final List<ToCrawl> nextListingToCrawls =extractToCrawls(element,NEXT_LISTING_URL_SELECTOR,DiscoveryLinkToCrawl.class,crawlParameters);

        return mergeToCrawls(offerToCrawls,nextListingToCrawls);
    }

   //      Extracts product results from every script in the page.

    private ArrayNode getResultsFromScript(final Element element) {
        final ArrayNode allResults = OBJECT_MAPPER.createArrayNode();
        final Set<String> productUrls = new LinkedHashSet<>();
        final Elements scripts = element.select(SCRIPT_SELECTOR);
        for (final Element script : scripts) {
            String scriptContent = script.data();
            if (scriptContent == null || scriptContent.trim().isEmpty()) {scriptContent = script.html();}
            if (scriptContent == null || scriptContent.trim().isEmpty()) {continue;}
            scriptContent = scriptContent
                    .replace("\\/", "/")
                    .replace("\\u002F", "/")
                    .replace("\\u002f", "/")
                    .replace("&amp;", "&");
            final Matcher matcher = PRODUCT_URL_PATTERN.matcher(scriptContent);
            while (matcher.find()) {
                final String productUrl = matcher.group(1);
                    if (productUrl != null && !productUrl.trim().isEmpty()) {
                            productUrls.add(productUrl);
                    }
            }
        }

        for (final String url : productUrls) {
            final ObjectNode productNode = OBJECT_MAPPER.createObjectNode();
            productNode.put("url", url);
            allResults.add(productNode);
        }
        return allResults;
    }

   //      Extracts all products from scripts

    private List<ToCrawl> extractOfferFromListing(
            final Element element,
            final BreadCrumb listingBreadcrumb ) {
        final List<ToCrawl> offerToCrawls = new ArrayList<>();
        final Set<String> productUrls = new LinkedHashSet<>();
        final JsonNode resultsNodes = getResultsFromScript(element);

        if (resultsNodes != null && resultsNodes.isArray()) {
            for (final JsonNode item : resultsNodes) {
                final String url = item.path("url").asText("");
                if (!url.trim().isEmpty()) {
                    productUrls.add(url);
                }
            }
        }
        for (final String url : productUrls) {
            final String absoluteUrl =crawlParameters.getAbsoluteUrlBuilder().build(url);
            if (absoluteUrl != null && !absoluteUrl.trim().isEmpty()) {
                ToCrawl offer = new OfferLinkToCrawl(absoluteUrl);
                offer.withBreadcrumbFromJob(listingBreadcrumb);
                offerToCrawls.add(offer);
            }
        }
        return offerToCrawls;
    }

    private BreadCrumb extractListingBreadcrumb(final Element element) {
        return breadcrumbListingParser.apply(element);
    }
}
