package com.workit.crawl.coolblue.plugins.identifier;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public final class OfferUrlBuilderTest {

    @Test
    public void testOfferPageUrl(){
        final String url = "https://www.coolblue.nl/product/978923/hp-omnibook-3-16-bu0950ndx.html";
        assertEquals(null, OfferUrlBuilder.INSTANCE.apply(url));//TODO
    }
    
    @Test
    public void testOfferPageUrlWithVariant(){
        final String url = "https://www.coolblue.nl/product/978924/hp-omnibook-3-16-bu0971ndx.html";
        assertEquals(null, OfferUrlBuilder.INSTANCE.apply(url));//TODO
    }
}
