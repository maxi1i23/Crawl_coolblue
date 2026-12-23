package com.workit.crawl.coolblue.data.fields.product.common;

import com.workit.crawl.api.model.brand.Brand;
import com.workit.crawl.api.model.brand.BrandOrOrganization;
import com.workit.crawl.coolblue.common.ParserWithCrawlParameters;
import com.workit.crawl.coolblue.plugins.CrawlParameters;
import org.jsoup.nodes.Element;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.apache.commons.lang3.StringUtils.isBlank;

public abstract class AbstractBrandParser extends ParserWithCrawlParameters<Element, Set<BrandOrOrganization>> {
    public AbstractBrandParser(CrawlParameters crawlParameters) {
        super(crawlParameters);
    }

    @Override
    public Set<BrandOrOrganization> apply(Element element) {
        final String rawBrand = extractRawBrand(element);
        return stringToBrand(rawBrand);
    }

    public abstract String extractRawBrand(final Element element);

    private Set<BrandOrOrganization> stringToBrand(final String brand){
        if (isBlank(brand)) return null;

        final Set<BrandOrOrganization> brands = newHashSet();
        brands.add(new Brand().withName(brand));
        return brands;
    }
}
