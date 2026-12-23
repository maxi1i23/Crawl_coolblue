package com.workit.crawl.coolblue.plugins.identifier;

import java.util.function.Function;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class DiscoveryUrlBuilder implements Function<String, String> {
    public static final DiscoveryUrlBuilder INSTANCE = new DiscoveryUrlBuilder();

    private DiscoveryUrlBuilder(){
    }

    @Override
    public String apply(String url) {
        if (isBlank(url))
            return null;

        //TODO

        return null;
    }
}
