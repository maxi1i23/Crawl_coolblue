package com.workit.crawl.coolblue.data.fields;

import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import com.workit.crawl.coolblue.data.fields.variant.Variant;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.Set;
import static com.workit.crawl.coolblue.api.jsoup.AttributeExtractor.extractFromAttribute;
import static com.workit.crawl.coolblue.api.jsoup.ElementSelector.selectElements;
import static java.util.stream.Collectors.toSet;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class AdditionalImagesParser extends ParserWithCrawlParameters<Element, Set<String>> {
    private static final String ADDITIONAL_IMAGES_SELECTOR = "#main-content li[data-index] img";
    private static final String ADDITIONAL_IMAGES_ATTRIBUTE = "src";
    
    private Variant variant;

    public AdditionalImagesParser(final CrawlParameters crawlParameters, 
                                final Variant variant) {
        super(crawlParameters); 
        this.variant = variant;
    }

    @Override
    public Set<String> apply(Element element) {
        final Elements imageElements = selectElements(element, ADDITIONAL_IMAGES_SELECTOR);

        return isEmpty(imageElements) ?
                null :
                extractImages(imageElements);
    }

    private Set<String> extractImages(final Elements imageElements){
        return imageElements
                .stream()
                .map(this::extractImage)
                .filter(StringUtils::isNotBlank)
                .collect(toSet());
    }

    private String extractImage(final Element element){
        final String image = extractFromAttribute(element, ADDITIONAL_IMAGES_ATTRIBUTE);
        return crawlParameters.getAbsoluteUrlBuilder().build(image);
    }
}
