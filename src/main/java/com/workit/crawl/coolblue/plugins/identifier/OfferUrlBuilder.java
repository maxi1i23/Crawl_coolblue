package com.workit.crawl.coolblue.plugins.identifier;

import java.util.function.Function;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class OfferUrlBuilder implements Function<String, String> {
    public static final OfferUrlBuilder INSTANCE = new OfferUrlBuilder();

    private OfferUrlBuilder(){
    }

    @Override
    public String apply(String url) {
//        if (isBlank(url))
//            return null;
//
//        //TODO
//
//        return null;
        if (isBlank(url))
            return null;

        final java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("/product/(\\d+)/")
                .matcher(url);

        return matcher.find() ? matcher.group(1) : null;
    }
}
