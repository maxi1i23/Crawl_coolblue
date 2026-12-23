
package com.workit.crawl.coolblue.api.json;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.Iterator;

import static java.lang.Integer.parseInt;
import static org.apache.commons.lang3.math.NumberUtils.isDigits;

public final class JsonNodeUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonNodeUtils() {

    }

    public static String extractValue(final JsonNode jsonNode,
                                      final String jsonSelector) {
        JsonNode child = fromJsonSelector(jsonNode, jsonSelector);

        if (child == null || child.isMissingNode() || child.isNull()) {
            return null;
        }

        return child.isValueNode() ? child.asText() : child.toString();
    }


    public static String extractScript(Element element, String search) {
        if (element == null || StringUtils.isBlank(search)) {
            return "";
        }

        Elements scripts = element.select("script");

        for (Element script : scripts) {
            String content = script.data();

            if (StringUtils.containsIgnoreCase(content, search)) {
                return content;
            }
        }

        return "";
    }

    public static JsonNode extractDataFromJson(Element element, String search) {
        if (element == null || StringUtils.isBlank(search)) {
            return null;
        }

        Elements scripts = element.select("script");

        for (Element script : scripts) {
            String content = script.data();

            if (!StringUtils.containsIgnoreCase(content, search)) {
                continue;
            }

            JsonNode result = parseToJsonNode(content);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    public static JsonNode parseToJsonNode(final String rawJson,
                                           final JsonParser.Feature feature) {
        if (StringUtils.isBlank(rawJson)) {
            return null;
        }

        try {
            ObjectMapper mapper = OBJECT_MAPPER.copy();

            if (feature != null) {
                mapper.configure(feature, true);
            }

            return mapper.readTree(rawJson.trim());
        } catch (IOException exception) {
            return null;
        }
    }

    public static JsonNode parseToJsonNode(final String rawJson) {
        if (StringUtils.isBlank(rawJson)) {
            return null;
        }

        try {
            return OBJECT_MAPPER.readTree(rawJson.trim());
        } catch (IOException exception) {
            return null;
        }
    }

        public static JsonNode fromJsonSelector(JsonNode jsonNode,
                                            final String selector) {
        if (jsonNode == null || StringUtils.isBlank(selector)) {
            return null;
        }

        String[] parts = selector.split(">");

        for (String part : parts) {
            String key = StringUtils.trim(part);

            if (StringUtils.isBlank(key)) {
                return null;
            }

            if ("*".equals(key)) {
                jsonNode = firstAvailableChild(jsonNode);
            } else if (jsonNode.isArray() && isDigits(key)) {
                int index = parseInt(key);

                if (index >= jsonNode.size()) {
                    return null;
                }

                jsonNode = jsonNode.get(index);
            } else if (jsonNode.isArray()) {
                jsonNode = findInArray(jsonNode, key);
            } else {
                jsonNode = jsonNode.get(key);
            }

            if (jsonNode == null || jsonNode.isMissingNode()
                    || jsonNode.isNull()) {
                return null;
            }
        }

        return jsonNode;
    }

    private static JsonNode findInArray(JsonNode array, String key) {
        for (JsonNode item : array) {
            if (item != null && item.isObject() && item.has(key)) {
                return item.get(key);
            }
        }

        return null;
    }

    private static JsonNode firstAvailableChild(JsonNode node) {
        if (node == null) {
            return null;
        }

        if (node.isArray()) {
            return node.size() > 0 ? node.get(0) : null;
        }

        if (node.isObject()) {
            Iterator<JsonNode> values = node.elements();

            while (values.hasNext()) {
                JsonNode value = values.next();

                if (value != null && !value.isNull()
                        && !value.isMissingNode()) {
                    return value;
                }
            }
        }

        return null;
    }

    public static boolean isEmpty(final JsonNode jsonNode) {
        return jsonNode == null
                || jsonNode.isNull()
                || jsonNode.isMissingNode()
                || jsonNode.isEmpty();
    }
}
