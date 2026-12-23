package com.workit.crawl.coolblue.data.fields.rating.review;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.jsoup.nodes.Element;

import java.util.Locale;

import static com.workit.crawl.coolblue.api.jsoup.LazyExtractor.extractValue;

public final class ReviewDateParser extends ParserWithCrawlParameters<Element, DateTime> {
    private static final String REVIEW_DATE_SELECTOR =
            "ul.webshop-layout-2wxoz9 > li:nth-child(2) > p.webshop-layout-1yskdgw";
    private Variant variant;

    private static final String DATE_PATTERN = "dd MMM yyyy";
    private static final Locale LOCALE = new Locale("nl", "NL");

    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormat
            .forPattern(DATE_PATTERN)
            .withLocale(LOCALE);

    public ReviewDateParser(final CrawlParameters crawlParameters, 
                            final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public DateTime apply(Element element) {
        final String rawReviewDate = extractValue(element, REVIEW_DATE_SELECTOR);
        return parseReviewDate(rawReviewDate);
    }

    private DateTime parseReviewDate(final String rawReviewDate) {
        if (rawReviewDate == null || rawReviewDate.trim().isEmpty())
            return null;

        try {
            return DATE_TIME_FORMAT
                    .parseLocalDate(rawReviewDate)
                    .toDateTime(LocalTime.MIDNIGHT)
                    .withZoneRetainFields(DateTimeZone.UTC);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
