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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(SpringJUnit4ClassRunner.class)
public final class CrawlOfferActionIntegration extends ActionIntegrationTest {

    public CrawlOfferActionIntegration() {
        super(CrawlOfferAction.class, CurrencyUnit.EUR);
    }

    @Before
    public void configureTester() {

        tester.setUseProxy(true);
        tester.setConnectToRemotePage(true);
        tester.setJobParameters(null);
        tester.setDoNotUseSniVerification(false);
    }

    @Test
//    @Ignore
    public void testOfferPage() throws TestException {
        final String url ="https://www.coolblue.nl/product/986133/apple-iphone-18-pro-256gb-bordeaux-rood.html";


        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(breadCrumbs.isEmpty());
        assertFalse(offerSpecifications.isEmpty());
    }

    @Test
//    @Ignore
    public void testOfferPageWithVariant() throws TestException {
        final String url =
//                "https://www.coolblue.nl/product/895125/philips-346e2cuae-00.html";
//               "https://www.coolblue.nl/product/978923/hp-omnibook-3-16-bu0950ndx.html";
         "https://www.coolblue.nl/product/986133/apple-iphone-18-pro-256gb-bordeaux-rood.html";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(offerSpecifications.isEmpty());
    }

    @Test
//    @Ignore
    public void customizedTest() throws TestException {
        final String url = "https://www.coolblue.nl/product/986133/apple-iphone-18-pro-256gb-bordeaux-rood.html";

        final Target target = new Target(url)
                .withToCrawlAdditionalInformations(new ToCrawlAdditionalInformations()
                .addInformation("key", new ToCrawlValue("value")));

        tester.testAction(CrawlOfferAction.class, target, CurrencyUnit.EUR);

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
