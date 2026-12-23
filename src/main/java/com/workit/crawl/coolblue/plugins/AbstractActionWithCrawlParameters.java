package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.engine.AbstractAction;
import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.coolblue.api.url.AbsoluteUrlBuilder;
import com.workit.crawler.managed.resources.Connector;

import static com.workit.crawl.coolblue.api.url.AbsoluteUrlBuilder.absoluteUrlBuilder;

public abstract class AbstractActionWithCrawlParameters extends AbstractAction {

    @Override
    public void doAction(Target target) {
        final CrawlParameters crawlParameters = buildCrawlParameters(target);
        crawl(crawlParameters);
    }

    public abstract void crawl(final CrawlParameters crawlParameters);

    private CrawlParameters buildCrawlParameters(final Target target) {
        final Connector connector = getResourceAccessor().getConnector();
        final AbsoluteUrlBuilder absoluteUrlBuilder = absoluteUrlBuilder(target.getUrl());

        return new CrawlParameters()
                .withTarget(target)
                .withAbsoluteUrlBuilder(absoluteUrlBuilder)
                .withConnector(connector)
                .withCrawlCache(crawlCache)
                .withCrawlCaptcha(crawlCaptcha)
                .withCurrencyUnit(defaultCurrency)
                .withJobContext(jobContext)
                .withOfferStorage(offerStorage)
                .withToCrawlStorage(toCrawlStorage)
                .withSiteMapStorage(siteMapStorage);
    }
}
