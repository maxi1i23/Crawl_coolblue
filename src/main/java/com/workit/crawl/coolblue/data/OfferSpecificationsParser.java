package com.workit.crawl.coolblue.data;

import com.workit.crawl.api.logging.Entity;
import com.workit.crawl.api.model.offer.OfferSpecification;
import com.workit.crawl.parsing.api.java8.model.offer.OfferSpecificationParsingTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.*;
import com.workit.crawl.coolblue.data.fields.breadcrumb.BreadcrumbOfferParser;
import com.workit.crawl.coolblue.data.fields.offers.OffersParser;
import com.workit.crawl.coolblue.data.fields.product.ProductsParser;
import com.workit.crawl.coolblue.data.fields.rating.RatingsAndReviewsParser;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import com.workit.crawl.coolblue.data.fields.variant.VariantsParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import java.util.ArrayList;
import java.util.List;

import static com.workit.crawl.api.model.offer.OfferSpecification.ENTITY_NAME;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class OfferSpecificationsParser extends ParserWithCrawlParameters<Element, List<OfferSpecification>> {

    public OfferSpecificationsParser(final CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public List<OfferSpecification> apply(final Element element) {
        final List<OfferSpecification> offerSpecifications = new ArrayList<>();

        final List<Variant> variants = new VariantsParser(crawlParameters).apply(element);

        if (isEmpty(variants))
            handleOfferSpecification(element, offerSpecifications, null);
        else
            variants.forEach(variant -> handleOfferSpecification(element, offerSpecifications, variant));

        return offerSpecifications;

    }
    private void handleOfferSpecification(final Element element,
                                          final List<OfferSpecification> offerSpecifications,
                                          final Variant variant) {
        final OfferSpecification offerSpecification = extractOfferSpecification(element,variant);

        if (offerSpecification != null)
            offerSpecifications.add(offerSpecification);
    }

    private OfferSpecification extractOfferSpecification(final Element element, final Variant variant) {
        return OfferSpecificationParsingTemplate
                .<Element>findOfferSpecification(new Entity(ENTITY_NAME))
                .withTitleParser(new TitleParser(crawlParameters, variant))
                .withUrlParser(new UrlParser(crawlParameters, variant))
                .withImageParser(new ImageParser(crawlParameters, variant))
                .withSkuParser(new SkuParser(crawlParameters, variant))
                .withDescriptionParser(new DescriptionParser(crawlParameters, variant))
                .withBreadCrumbParser(new BreadcrumbOfferParser(crawlParameters))
                .withTypeAndQuantityParser(new ProductsParser(crawlParameters, variant))
                .withOffersParser(new OffersParser(crawlParameters, variant))
                .withRatingsAndReviewsParser(new RatingsAndReviewsParser(crawlParameters, variant))
                .withAdditionalImagesParser(new AdditionalImagesParser(crawlParameters, variant))
                .apply(element);
    }
}
