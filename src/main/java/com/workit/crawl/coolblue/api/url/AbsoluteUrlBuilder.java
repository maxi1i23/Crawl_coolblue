package com.workit.crawl.coolblue.api.url;

import com.workit.crawler.managed.resources.text.ContentResponse;

import java.net.MalformedURLException;
import java.net.URL;

import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.apache.commons.lang3.StringUtils.startsWith;

public final class AbsoluteUrlBuilder {
    private static final String HTTP = "http";

    private final URL baseUrl;

    private AbsoluteUrlBuilder(final URL baseUrl) {
        this.baseUrl = baseUrl;
    }

    public static AbsoluteUrlBuilder absoluteUrlBuilder(final String baseUrl) {
        try {
            return new AbsoluteUrlBuilder(new URL(baseUrl));
        } catch (final MalformedURLException malformedUrlException) {
            throw new RuntimeException(malformedUrlException);
        }
    }

    public static AbsoluteUrlBuilder absoluteUrlBuilder(final ContentResponse response) {
        if (response == null) return null;

        final String requestUrl = response.getRequestUrl();

        return absoluteUrlBuilder(isBlank(requestUrl) ?
                response.getResponseUrl() :
                requestUrl
        );
    }

    public String build(final String relativePath) {
        return baseUrl == null || isBlank(relativePath) || startsWith(relativePath, HTTP) ?
                relativePath :
                transformPath(relativePath);
    }

    private String transformPath(final String relativePath) {
        try {
            return new URL(baseUrl, relativePath).toString();
        } catch (final MalformedURLException malformedUrlException) {
            throw new RuntimeException(malformedUrlException);
        }
    }
}
