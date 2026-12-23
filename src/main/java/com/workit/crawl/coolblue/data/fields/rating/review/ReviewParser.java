package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.api.model.rating.Review;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

public final class ReviewParser extends ParserWithCrawlParameters<Element, Review> {
    private Variant variant;

    public ReviewParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public Review apply(Element element) {
        return new Review()
                .withRating(new ReviewRatingParser(crawlParameters, variant).apply(element))
                .withDate(new ReviewDateParser(crawlParameters, variant).apply(element))
                .withUser(new ReviewUserParser(crawlParameters, variant).apply(element))
                .withBody(new ReviewBodyParser(crawlParameters, variant).apply(element))
                .withTitle(new ReviewTitleParser(crawlParameters, variant).apply(element))
                .withUrl(new ReviewUrlParser(crawlParameters, variant).apply(element));
    }

    public static boolean isValidReview(final Review review){
        return review != null;
    }
}
