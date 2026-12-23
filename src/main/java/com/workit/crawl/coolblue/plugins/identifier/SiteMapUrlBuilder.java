package com.workit.crawl.coolblue.plugins.identifier;

import java.util.function.Function;

public final class SiteMapUrlBuilder implements Function<String, String> {
    public static final SiteMapUrlBuilder INSTANCE = new SiteMapUrlBuilder();

    private SiteMapUrlBuilder(){
    }

    @Override
    public String apply(String url) {
        return DiscoveryUrlBuilder.INSTANCE.apply(url);
    }
}
