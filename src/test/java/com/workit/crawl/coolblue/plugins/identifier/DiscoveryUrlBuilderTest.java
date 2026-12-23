package com.workit.crawl.coolblue.plugins.identifier;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public final class DiscoveryUrlBuilderTest {

    @Test
    public void testHomePageUrl(){
        final String url = "https://www.coolblue.nl/";
        assertEquals(null, DiscoveryUrlBuilder.INSTANCE.apply(url));//TODO
    }

    @Test
    public void testCategoryPageUrl(){
        final String url = "https://www.coolblue.nl/ons-assortiment";
        assertEquals(null, DiscoveryUrlBuilder.INSTANCE.apply(url));//TODO
    }

    @Test
    public void testListingPageUrl(){
        final String url = "https://www.coolblue.nl/laptops/windows-home";
        assertEquals(null, DiscoveryUrlBuilder.INSTANCE.apply(url));//TODO
    }
    
    @Test
    public void testNextListingPageUrl(){
        final String url = "https://www.coolblue.nl/laptops/windows-home?pagina=2";
        assertEquals(null, DiscoveryUrlBuilder.INSTANCE.apply(url));//TODO
    }
}
