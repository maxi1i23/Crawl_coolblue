package com.workit.crawl.coolblue.data.fields.rating;

import com.workit.crawl.api.model.rating.RatingsAndReviews;
import com.workit.crawl.parsing.api.java8.model.rating.RatingsAndReviewsParsingTemplate;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.data.fields.rating.rating.RatingUrlParser;
import com.workit.crawl.coolblue.data.fields.rating.rating.RatingValueParser;
import com.workit.crawl.coolblue.data.fields.rating.rating.RatingsCountParser;
import com.workit.crawl.coolblue.data.fields.rating.review.ReviewsCountParser;
import com.workit.crawl.coolblue.data.fields.rating.review.ReviewsParser;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.jsoup.nodes.Element;

import java.math.BigDecimal;

public final class RatingsAndReviewsParser extends ParserWithCrawlParameters<Element, RatingsAndReviews> {
    
    private Variant variant;

    public RatingsAndReviewsParser(final CrawlParameters crawlParameters, 
                                    final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public RatingsAndReviews apply(Element element) {
        final Long ratingsCount =
                new RatingsCountParser(crawlParameters, variant).apply(element);

        final BigDecimal ratingValue =
                new RatingValueParser(crawlParameters, variant).apply(element);

        return hasRatingsAndReviews(ratingsCount, ratingValue)
                ? extractRatingsAndReviews(ratingsCount, ratingValue, element)
                : null;
    }

    private boolean hasRatingsAndReviews(final Long ratingsCount,
                                         final BigDecimal ratingValue) {
        final boolean hasRatingsCount =
                ratingsCount != null && ratingsCount > 0;

        final boolean hasRatingValue =
                ratingValue != null &&
                        ratingValue.compareTo(BigDecimal.ZERO) > 0;

        return hasRatingsCount || hasRatingValue;
    }

    private RatingsAndReviews extractRatingsAndReviews(final Long ratingsCount,
                                                       final BigDecimal ratingValue,
                                                       final Element element) {
        return RatingsAndReviewsParsingTemplate
                .<Element>findRatingsAndReviews()
                .withDefaultRatingSystem()
                .withRatingValueParser(data -> ratingValue)
                .withUrlParser(new RatingUrlParser(crawlParameters, variant))
                .withRatingsCountParser(data -> ratingsCount)
                .withReviewsCountParser(data -> ratingsCount)
                .withReviewsCountParser(new ReviewsCountParser(crawlParameters, variant))
                .withReviewsParser(new ReviewsParser(crawlParameters, variant))
                .apply(element);
    }
}
