package com.workit.crawl.coolblue.data.fields.variant;

import com.fasterxml.jackson.databind.JsonNode;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;

public final class VariantParser
        extends ParserWithCrawlParameters<JsonNode, Variant> {

    private static final String IMAGE_URL = "https://image.coolblue.nl/max/700xauto/products/";
    private final String propertyName;

    public VariantParser(final CrawlParameters crawlParameters,
                         final String propertyName) {
        super(crawlParameters);
        this.propertyName = propertyName.toLowerCase();
    }

    @Override
    public Variant apply(JsonNode value) {
        final JsonNode product = value.path("products").path(0);
        if (!product.hasNonNull("id"))
            return null;

        final Variant variant = new Variant()
                .withSku(product.path("id").asText())
                .withTitle(product.path("name").asText(null))
                .withUrl(product.path("urls").path("product").asText(null))
                .withAvailability(product.path("availabilityState").asText(null));

        final JsonNode price = product.path("salesPrice").path("includingVat");
        if (price.isNumber())
            variant.withPrice(price.asText().replace('.', ','));

        final JsonNode imageId = product.path("mediaGallery").path("items")
                .path(0).path("image").path("id");
        if (imageId.isTextual())
            variant.withImage(IMAGE_URL + imageId.asText());


        final String label = value.path("name").asText(null);
        if (propertyName.contains("kleur"))
            variant.withColor(label);
        else
            variant.withSize(label);

        return variant;
    }
}