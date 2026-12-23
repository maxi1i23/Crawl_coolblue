package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.logging.ExceptionLog;
import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.storage.configuration.targets.ToCrawlAdditionalInformations;
import com.workit.crawl.storage.configuration.targets.ToCrawlValue;
import com.workit.crawl.testing.exceptions.TestException;
import org.joda.money.CurrencyUnit;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.HashMap;
import java.util.Map;

import static com.workit.crawl.coolblue.common.JobContextReader.BRAND_FILTER;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(SpringJUnit4ClassRunner.class)
public final class CrawlDiscoveryActionIntegration extends ActionIntegrationTest {

    public CrawlDiscoveryActionIntegration() {
        super(CrawlDiscoveryAction.class, CurrencyUnit.EUR);
    }

    @Before
    public void configureTester() {
        //TODO
        tester.setUseProxy(true);
        tester.setConnectToRemotePage(true);
        tester.setJobParameters(null);
        tester.setDoNotUseSniVerification(false);
        Map<String, String> parameters = new HashMap<>();
        parameters.put(BRAND_FILTER, "Whirlpool;GE;LG Electronics;Samsung;Electrolux;Bosch;Frigidaire;KitchenAid;Cafe;GE Profile;Amana;Maytag;Hotpoint;Haier;Gallery;Gladiator");
        parameters.put("GET_OFFER_FROM_LISTING", "true");
        tester.setJobParameters(parameters);
    }

    @Test
//    @Ignore
    public void testHomePage() throws TestException {
        final String url = "https://www.coolblue.nl/";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(breadCrumbs.isEmpty());
        assertFalse(toCrawls.isEmpty());
    }

    @Test
//    @Ignore
    public void testCategoryPage() throws TestException {
        final String url = "https://www.coolblue.nl/ons-assortiment";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
        assertFalse(breadCrumbs.isEmpty());
    }

    @Test
//    @Ignore
    public void testListingPage() throws TestException {
        final String url = "https://www.coolblue.nl/mobiele-telefoons/smartphones";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
    }
    
    @Test
//    @Ignore
    public void testNextListingPage() throws TestException {
        final String url = "https://www.coolblue.nl/mobiele-telefoons/smartphones?pagina=2";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
    }

    @Test
//    @Ignore
    public void customizedTest() throws TestException {
        final String url = "https://www.coolblue.nl/mobiele-telefoons/smartphones";

        final Target target = new Target(url)
                .withToCrawlAdditionalInformations(new ToCrawlAdditionalInformations()
                        .addInformation("key", new ToCrawlValue("value")));

        tester.testAction(CrawlDiscoveryAction.class, target, CurrencyUnit.EUR);

        exceptions = tester.getLogListByType(ExceptionLog.class);
        toCrawls = tester.getToCrawlList();
        breadCrumbs = tester.getBreadCrumbs();
        offerSpecifications = tester.getOfferSpecifications();

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
        assertFalse(breadCrumbs.isEmpty());
        assertFalse(offerSpecifications.isEmpty());
    }
}
