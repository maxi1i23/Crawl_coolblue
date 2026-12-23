package com.workit.crawl.coolblue.common;

import com.workit.crawl.coolblue.plugins.CrawlParameters;

import java.util.function.Function;

/**
 * Its implementation forces to provide a CrawlParameters
 * So, variables from CrawlXxxAction are near
 *
 * @param <Y> represents the return type
 */
public abstract class ParserWithCrawlParameters<X, Y> implements Function<X, Y> {
    protected CrawlParameters crawlParameters;

    public ParserWithCrawlParameters(final CrawlParameters crawlParameters){
        this.crawlParameters = crawlParameters;
    }
}
