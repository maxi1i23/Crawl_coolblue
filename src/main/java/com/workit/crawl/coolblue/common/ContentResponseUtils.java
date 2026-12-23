package com.workit.crawl.coolblue.common;

import com.fasterxml.jackson.databind.JsonNode;
import com.workit.crawler.managed.resources.http.response.Entity;
import com.workit.crawler.managed.resources.http.response.HttpContentResponse;
import com.workit.crawler.managed.resources.text.ContentResponse;

import static com.workit.crawl.coolblue.api.json.JsonNodeUtils.parseToJsonNode;

public final class ContentResponseUtils {

    public static String contentResponseToString(final ContentResponse contentResponse) {
        if (contentResponse == null)
            return null;

        final HttpContentResponse httpContentResponse = contentResponse.getContent();
        if (httpContentResponse == null) return null;

        final Entity entity = httpContentResponse.getEntity();
        return entity == null ?
                null :
                entity.getBodyAsString();
    }

    public static JsonNode contentResponseToJsonNode(final ContentResponse contentResponse) {
        final String rawJson = contentResponseToString(contentResponse);
        return parseToJsonNode(rawJson);
    }
}
