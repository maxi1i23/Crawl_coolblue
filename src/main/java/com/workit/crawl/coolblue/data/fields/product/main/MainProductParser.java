package com.workit.crawl.coolblue.data.fields.product.main;

import com.workit.crawl.api.logging.Entity;
import com.workit.crawl.api.model.offer.TypeAndQuantity;
import com.workit.crawl.api.model.product.OfferedProduct;
import com.workit.crawl.parsing.api.java8.model.product.ProductParsingTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.product.main.fields.BrandParser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.NameParser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.DescriptionParser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.ImageParser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.SkuParser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.Gtin13Parser;
import com.workit.crawl.coolblue.data.fields.product.main.fields.MpnParser;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import static java.math.BigDecimal.ONE;

public final class MainProductParser extends ParserWithCrawlParameters<Element, TypeAndQuantity> {
    private Variant variant;

    public MainProductParser(final CrawlParameters crawlParameters, final Variant variant) {
        super(crawlParameters);
        this.variant = variant;
    }

    @Override
    public TypeAndQuantity apply(Element element) {
        final ProductParsingTemplate<Element> productExtractor = ProductParsingTemplate
                .<Element>findProduct(new Entity(OfferedProduct.ENTITY_NAME))
                .withBrandOrOrganizationParser(new BrandParser(crawlParameters, variant))
                .withNameParser(new NameParser(crawlParameters, variant))
                .withDescriptionParser(new DescriptionParser(crawlParameters, variant))
                .withImageParser(new ImageParser(crawlParameters, variant))
                .withSkuParser(new SkuParser(crawlParameters, variant))
                .withGtn13Parser(new Gtin13Parser(crawlParameters, variant))
                .withMpnParser(new MpnParser(crawlParameters, variant));

        return new TypeAndQuantity()
                .withOfferedProduct(productExtractor.apply(element))
                .withAmount(ONE);
    }
}
