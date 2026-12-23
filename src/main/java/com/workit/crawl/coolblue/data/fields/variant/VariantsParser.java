package com.workit.crawl.coolblue.data.fields.variant;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import static java.util.stream.Collectors.toList;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class VariantsParser
        extends ParserWithCrawlParameters<Element, List<Variant>> {

    private static final String VARIANT_BLOC_SELECTOR = "script";
    private static final String VARIANTS_KEY = "\"discriminants\":";
    private static final Pattern PUSH_PATTERN = Pattern.compile("self\\.__next_f\\.push\\((\\[.*\\])\\)", Pattern.DOTALL);
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public VariantsParser(final CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public List<Variant> apply(Element element) {
        final Elements variantElements =
                selectElements(element, VARIANT_BLOC_SELECTOR);

        if (isEmpty(variantElements))
            return null;

        final List<Variant> variants = extractVariants(variantElements);
        return variants.isEmpty() ? null : variants;
    }

    private List<Variant> extractVariants(final Elements variantElements) {
        return stream(extractProperties(variantElements))
                .flatMap(property -> stream(property.path("values"))
                        .map(new VariantParser(crawlParameters,
                                property.path("displayName").asText(""))))
                .filter(Objects::nonNull)
                .collect(toList());
    }


    private JsonNode extractProperties(final Elements scripts) {
        final StringBuilder payload = new StringBuilder();

        for (final Element script : scripts) {
            final Matcher matcher = PUSH_PATTERN.matcher(script.data());
            if (matcher.find())
                payload.append(readJson(matcher.group(1)).path(1).asText(""));
        }

        final int start = payload.indexOf(VARIANTS_KEY);
        return start < 0 ?
                OBJECT_MAPPER.createArrayNode() :
                readJson(payload.substring(start + VARIANTS_KEY.length()));
    }

    private JsonNode readJson(final String json) {
        try (JsonParser parser = OBJECT_MAPPER.getFactory().createParser(json)) {
            final JsonNode node = OBJECT_MAPPER.readTree(parser);
            return node == null ? OBJECT_MAPPER.createArrayNode() : node;
        } catch (IOException e) {
            return OBJECT_MAPPER.createArrayNode();
        }
    }

    private static Stream<JsonNode> stream(final JsonNode node) {
        return StreamSupport.stream(node.spliterator(), false);
    }
}