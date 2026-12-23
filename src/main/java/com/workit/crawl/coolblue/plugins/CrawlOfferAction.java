package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.Directive;
import com.workit.crawl.api.descriptor.ActionDescription;
import com.workit.crawl.api.engine.AbstractAction;
import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.api.model.offer.OfferSpecification;
import com.workit.crawl.common.entity.resource.WebPageResource;
import com.workit.crawl.storage.input.service.UrlBuilderDescription;
import com.workit.crawl.storage.unique.IUniqueUrlBuilder;
import com.workit.crawl.coolblue.data.fields.variant.VariantToCrawlsParser;
import com.workit.crawl.coolblue.page.OfferPageParser;
import com.workit.crawl.coolblue.plugins.error.HttpErrorHandler;
import com.workit.crawl.coolblue.plugins.identifier.OfferUrlBuilder;
import com.workit.crawler.managed.resources.Connector;
import com.workit.crawler.managed.resources.error.CustomErrorHandlerProxy;
import com.workit.crawler.managed.resources.text.ContentResponse;
import org.jsoup.nodes.Element;

import java.util.List;
import java.util.Set;

import static com.google.common.collect.Lists.newArrayList;
import static com.google.common.collect.Sets.newHashSet;
import static com.workit.crawl.common.entity.resource.WebPageResources.INFORMATION_PAGE;
import static com.workit.crawl.common.entity.resource.WebPageResources.OFFER_PAGE;
import static com.workit.crawl.coolblue.common.GetRequestCreator.connect;
import static com.workit.crawl.coolblue.page.PageParser.applyFirstMatchedParser;
import static org.springframework.util.CollectionUtils.isEmpty;

@ActionDescription(
        name = "Coolblue plugin",
        description = "Coolblue plugin for www.coolblue.nl crawling offer page.",
        directive = Directive.CRAWL_OFFER_DIRECTIVE,
        domains = {"www.coolblue.nl"})
@UrlBuilderDescription(
        name = "Coolblue unique Offer URL builder",
        description = "Coolblue unique Offer URL builder",
        directive = Directive.CRAWL_OFFER_DIRECTIVE,
        domains = {"www.coolblue.nl"})
public final class CrawlOfferAction extends AbstractActionWithCrawlParameters implements IUniqueUrlBuilder {

    @Override
    public void crawl(final CrawlParameters crawlParameters) {
        final Target target = crawlParameters.getTarget();
        final Connector connector = crawlParameters.getConnector();

        final ContentResponse contentResponse = connect(connector, OFFER_PAGE, target.getUrl());

        if (contentResponse != null)
            parseResponseAndStoreResult(crawlParameters, contentResponse);
    }

    @Override
    public Set<WebPageResource> getDeclaredResourceTargets() {
        return newHashSet(OFFER_PAGE, INFORMATION_PAGE);
    }

    @Override
    public String buildUniqueUrlIdentifier(String url) {
        return OfferUrlBuilder.INSTANCE.apply(url);
    }

    @Override
    public List<CustomErrorHandlerProxy> getDeclaredHttpErrorHandlers() {
        return newArrayList(new HttpErrorHandler());
    }

    private void parseResponseAndStoreResult(final CrawlParameters crawlParameters,
                                             final ContentResponse contentResponse) {
        final Element element = contentResponse.getContentAsDocument();
        final List<OfferSpecification> offerSpecifications = applyFirstMatchedParser(newArrayList(new OfferPageParser(crawlParameters)), element);

        if (!isEmpty(offerSpecifications))
            offerStorage.store(offerSpecifications, OFFER_PAGE);
        
        final List<ToCrawl> variantToCrawls = new VariantToCrawlsParser(crawlParameters)
                .apply(element);

        if (!isEmpty(variantToCrawls))
            toCrawlStorage.store(variantToCrawls, OFFER_PAGE);
    }
}
