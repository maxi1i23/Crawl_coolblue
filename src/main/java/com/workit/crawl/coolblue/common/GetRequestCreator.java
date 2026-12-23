package com.workit.crawl.coolblue.common;

import com.workit.crawl.common.entity.resource.WebPageResource;
import com.workit.crawler.managed.resources.Connector;
import com.workit.crawler.managed.resources.http.HttpGetRequest;
import com.workit.crawler.managed.resources.http.RequestConfiguration;
import com.workit.crawler.managed.resources.text.ContentResponse;

import java.net.MalformedURLException;
import java.net.URL;

import static com.workit.crawler.managed.resources.http.RequestConfiguration.createRequestConfiguration;
import static org.apache.commons.lang3.StringUtils.isBlank;

public final class GetRequestCreator {

    public static ContentResponse connect(final Connector connector,
                                        final WebPageResource webPageResource,
                                        final String url) {
        if (isBlank(url))
            return null;

        final HttpGetRequest httpGetRequest = buildRequest(webPageResource, url);
        return connector.requestAndGetContent(httpGetRequest);
    }

    private static HttpGetRequest buildRequest(final WebPageResource resource,
                                               final String url) {
        return HttpGetRequest
                .get(url)
                .withRequestConfiguration(buildDefaultRequestConfiguration(url))
                .onResource(resource);
    }

    private static RequestConfiguration buildDefaultRequestConfiguration(final String url) {
        return createRequestConfiguration()
                .withHeader("Host", getHost(url), RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8", RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("Accept-Language", "fr,fr-FR;q=0.9,en-US;q=0.8,en;q=0.7",RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("Sec-Fetch-Dest", "document", RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("Sec-Fetch-Mode", "navigate", RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("Sec-Fetch-Site", "none", RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("TE", "trailers", RequestConfiguration.ConfigurationType.FORCE_WRITE)
                .withHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:162.0) Gecko/20100101 Firefox/162.0", RequestConfiguration.ConfigurationType.FORCE_WRITE);

    }

    private static String getHost(final String url) {
        try {
            return new URL(url).getHost();
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
