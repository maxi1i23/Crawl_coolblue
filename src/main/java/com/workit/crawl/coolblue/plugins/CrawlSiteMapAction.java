package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.Directive;
import com.workit.crawl.api.descriptor.ActionDescription;
import com.workit.crawl.api.engine.AbstractAction;
import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.api.model.offer.BreadCrumb;
import com.workit.crawl.common.entity.resource.WebPageResource;
import com.workit.crawl.common.entity.resource.WebPageResources;
import com.workit.crawl.storage.input.service.UrlBuilderDescription;
import com.workit.crawl.storage.unique.IUniqueUrlBuilder;
import com.workit.crawl.coolblue.data.fields.breadcrumb.BreadcrumbListingParser;
import com.workit.crawl.coolblue.page.CategoryPageParser;
import com.workit.crawl.coolblue.page.HomePageParser;
import com.workit.crawl.coolblue.page.ListingPageParser;
import com.workit.crawl.coolblue.page.PageParser;
import com.workit.crawl.coolblue.plugins.error.HttpErrorHandler;
import com.workit.crawl.coolblue.plugins.identifier.SiteMapUrlBuilder;
import com.workit.crawler.managed.resources.Connector;
import com.workit.crawler.managed.resources.error.CustomErrorHandlerProxy;
import com.workit.crawler.managed.resources.text.ContentResponse;
import org.jsoup.nodes.Element;

import java.util.List;
import java.util.Set;

import static com.google.common.collect.Lists.newArrayList;
import static com.google.common.collect.Sets.newHashSet;
import static com.workit.crawl.common.entity.resource.WebPageResources.LISTING_PAGE;
import static com.workit.crawl.coolblue.common.GetRequestCreator.connect;
import static com.workit.crawl.coolblue.page.PageParser.applyFirstMatchedParser;
import static org.springframework.util.CollectionUtils.isEmpty;

@ActionDescription(
        name = "Coolblue plugin",
        description = "Coolblue plugin for www.coolblue.nl crawling listing page.",
        directive = Directive.SITE_MAP_DISCOVERY_DIRECTIVE,
        domains = {"www.coolblue.nl"})
@UrlBuilderDescription(
        name = "Coolblue unique Listing URL builder",
        description = "Coolblue unique Listing URL builder",
        directive = Directive.SITE_MAP_DISCOVERY_DIRECTIVE,
        domains = {"www.coolblue.nl"})
public final class CrawlSiteMapAction extends AbstractActionWithCrawlParameters implements IUniqueUrlBuilder {

    @Override
    public void crawl(CrawlParameters crawlParameters) {
        final Target target = crawlParameters.getTarget();
        final Connector connector = crawlParameters.getConnector();
        final ContentResponse contentResponse = connect(connector, WebPageResources.LISTING_PAGE, target.getUrl());

        if (contentResponse != null)
            parseResponseAndStoreResult(crawlParameters, contentResponse);
    }

    @Override
    public Set<WebPageResource> getDeclaredResourceTargets() {
        return newHashSet(LISTING_PAGE);
    }

    @Override
    public String buildUniqueUrlIdentifier(String url) {
        return SiteMapUrlBuilder.INSTANCE.apply(url);
    }

    @Override
    public List<CustomErrorHandlerProxy> getDeclaredHttpErrorHandlers() {
        return newArrayList(new HttpErrorHandler());
    }

    private void parseResponseAndStoreResult(final CrawlParameters crawlParameters,
                                             final ContentResponse contentResponse) {
        final Element element = contentResponse.getContentAsDocument();
        final List<ToCrawl> toCrawls = applyFirstMatchedParser(buildPageParsers(crawlParameters), element);

        if (!isEmpty(toCrawls)) {
            toCrawlStorage.store(toCrawls, LISTING_PAGE);
            return;
        }

        final BreadCrumb breadCrumb = new BreadcrumbListingParser(crawlParameters)
                .apply(element);

        if (breadCrumb != null)
            siteMapStorage.store(breadCrumb, LISTING_PAGE);
    }

    private List<PageParser<Element, ToCrawl>> buildPageParsers(final CrawlParameters crawlParameters){
        return newArrayList(
                new HomePageParser(crawlParameters, true),
                new CategoryPageParser(crawlParameters, true),
                new ListingPageParser(crawlParameters, true)
        );
    }
}
