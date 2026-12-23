package com.workit.crawl.coolblue.common;

import com.workit.crawl.common.entity.resource.WebPageResource;
import com.workit.crawler.managed.resources.Connector;
import com.workit.crawler.managed.resources.http.HttpPostRequest;
import com.workit.crawler.managed.resources.http.HttpPostRequestBuilder;
import com.workit.crawler.managed.resources.http.RequestConfiguration;
import com.workit.crawler.managed.resources.text.ContentResponse;
import org.apache.http.entity.ContentType;

import java.util.Map;

import static com.workit.crawler.managed.resources.http.RequestConfiguration.createRequestConfiguration;
import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.apache.commons.lang3.StringUtils.isNotBlank;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class PostRequestCreator {

    public static ContentResponse connect(final Connector connector,
                                        final WebPageResource resource,
                                        final String url,
                                        final Map<String, String> bodyParameters) {
        final HttpPostRequest httpPostRequest = createDefaultPostRequest(resource, url, bodyParameters);

        return httpPostRequest == null ?
                null :
                connector.requestAndGetContent(httpPostRequest);
    }

    public static ContentResponse connect(final Connector connector,
                                        final WebPageResource resource,
                                        final String url,
                                        final String entity,
                                        final ContentType contentType) {
        final HttpPostRequest httpPostRequest = createDefaultPostRequest(resource, entity, url, contentType);

        return httpPostRequest == null ?
                null :
                connector.requestAndGetContent(httpPostRequest);
    }

    private static HttpPostRequest createDefaultPostRequest(final WebPageResource resource,
                                                           final String url,
                                                           final Map<String, String> bodyParameters) {
        if (isBlank(url))
            return null;

        final HttpPostRequestBuilder httpPostRequestBuilder = HttpPostRequest.get(url);

        if (!isEmpty(bodyParameters))
            httpPostRequestBuilder.withParameters(bodyParameters);

        return httpPostRequestBuilder
                .withRequestConfiguration(buildDefaultRequestConfiguration())
                .onResource(resource);
    }

    private static HttpPostRequest createDefaultPostRequest(final WebPageResource resource,
                                                           final String entity,
                                                           final String url,
                                                           final ContentType contentType) {
        if (isBlank(url))
            return null;

        final HttpPostRequestBuilder httpPostRequestBuilder = HttpPostRequest.get(url);

        if (isNotBlank(entity))
            httpPostRequestBuilder.withEntity(entity, contentType);

        return httpPostRequestBuilder
                .withRequestConfiguration(buildDefaultRequestConfiguration())
                .onResource(resource);
    }

    private static RequestConfiguration buildDefaultRequestConfiguration() {
        return createRequestConfiguration();//TODO
    }
}
