package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.api.model.rating.Review;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.rating.review.ReviewParser;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.Collection;
import java.util.List;

import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import static java.util.stream.Collectors.toList;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class ReviewsParser extends ParserWithCrawlParameters<Element, Collection<? extends Review>> {
    private static final String REVIEWS_SELECTOR = "div.webshop-layout-19e5vmk";
    
    private Variant variant;

    public ReviewsParser(final CrawlParameters crawlParameters, 
                        final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public Collection<? extends Review> apply(Element element) {
        final Elements reviewsElements = selectElements(element, REVIEWS_SELECTOR);

        if (isEmpty(reviewsElements))
            return java.util.Collections.emptyList();
            return extractReviews(reviewsElements);
    }

    private List<Review> extractReviews(final Elements reviewsElements) {
        return reviewsElements
                .stream()
                .map(new ReviewParser(crawlParameters, variant))
                .filter(ReviewParser::isValidReview)
                .collect(toList());
    }
}
