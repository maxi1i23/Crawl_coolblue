package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.api.service.*;
import com.workit.crawl.coolblue.api.url.AbsoluteUrlBuilder;
import com.workit.crawler.managed.resources.Connector;
import com.workit.crawler.managed.resources.text.ContentResponse;
import org.joda.money.CurrencyUnit;

/**
 * Regroup all protected variables of CrawlXxxAction including Target from entry point
 * Useful to avoid passing each parameter one by one through functions and classes which is really tedious
 */
public final class CrawlParameters {
    private OfferStorage offerStorage;
    private ToCrawlStorage toCrawlStorage;
    private SiteMapStorage siteMapStorage;
    private CurrencyUnit defaultCurrency;
    private CrawlCache crawlCache;
    private CrawlCaptcha crawlCaptcha;
    private JobContext jobContext;

    private Connector connector;
    private AbsoluteUrlBuilder absoluteUrlBuilder;
    private Target target;

    public OfferStorage getOfferStorage() {
        return offerStorage;
    }

    public ToCrawlStorage getToCrawlStorage() {
        return toCrawlStorage;
    }

    public SiteMapStorage getSiteMapStorage() {
        return siteMapStorage;
    }

    public CurrencyUnit getDefaultCurrency() {
        return defaultCurrency;
    }

    public CrawlCache getCrawlCache() {
        return crawlCache;
    }

    public CrawlCaptcha getCrawlCaptcha() {
        return crawlCaptcha;
    }

    public JobContext getJobContext() {
        return jobContext;
    }

    public Connector getConnector() {
        return connector;
    }

    public AbsoluteUrlBuilder getAbsoluteUrlBuilder() {
        return absoluteUrlBuilder;
    }

    public Target getTarget(){
        return target;
    }

    public CrawlParameters withAbsoluteUrlBuilder(AbsoluteUrlBuilder absoluteUrlBuilder) {
        this.absoluteUrlBuilder = absoluteUrlBuilder;
        return this;
    }

    public CrawlParameters withOfferStorage(final OfferStorage offerStorage) {
        this.offerStorage = offerStorage;
        return this;
    }

    public CrawlParameters withToCrawlStorage(final ToCrawlStorage toCrawlStorage) {
        this.toCrawlStorage = toCrawlStorage;
        return this;
    }

    public CrawlParameters withSiteMapStorage(final SiteMapStorage siteMapStorage) {
        this.siteMapStorage = siteMapStorage;
        return this;
    }

    public CrawlParameters withCurrencyUnit(final CurrencyUnit defaultCurrency) {
        this.defaultCurrency = defaultCurrency;
        return this;
    }

    public CrawlParameters withCrawlCache(final CrawlCache crawlCache) {
        this.crawlCache = crawlCache;
        return this;
    }

    public CrawlParameters withCrawlCaptcha(final CrawlCaptcha crawlCaptcha) {
        this.crawlCaptcha = crawlCaptcha;
        return this;
    }

    public CrawlParameters withJobContext(final JobContext jobContext) {
        this.jobContext = jobContext;
        return this;
    }

    public CrawlParameters withConnector(final Connector connector) {
        this.connector = connector;
        return this;
    }

    public CrawlParameters withTarget(final Target target){
        this.target = target;
        return this;
    }
}
