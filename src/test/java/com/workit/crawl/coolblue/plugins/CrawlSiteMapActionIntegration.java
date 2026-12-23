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
public final class CrawlSiteMapActionIntegration extends ActionIntegrationTest {

    public CrawlSiteMapActionIntegration() {
        super(CrawlSiteMapAction.class, CurrencyUnit.EUR);
    }

    @Before
    public void configureTester(){
        //TODO
        tester.setUseProxy(false);
        tester.setConnectToRemotePage(true);
        tester.setJobParameters(null);
        tester.setDoNotUseSniVerification(false);
    }

    @Test
    @Ignore
    public void testHomePage() throws TestException {
        final String url = "https://www.coolblue.nl/";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
    }

    @Test
    @Ignore
    public void testCategoryPage() throws TestException {
        final String url = "https://www.coolblue.nl/ons-assortiment";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertFalse(toCrawls.isEmpty());
    }

    @Test
    @Ignore
    public void testListingPage() throws TestException {
        final String url = "https://www.coolblue.nl/laptops/windows-home";

        connect(url);

        assertTrue(exceptions.isEmpty());
        assertTrue(toCrawls.isEmpty());
        assertFalse(breadCrumbs.isEmpty());
    }

    @Test
    @Ignore
    public void customizedTest() throws TestException {
        final String url = "";//TODO

        final Target target = new Target(url)
                .withToCrawlAdditionalInformations(new ToCrawlAdditionalInformations()
                        .addInformation("key", new ToCrawlValue("value")));//TODO

        tester.testAction(CrawlSiteMapAction.class, target, CurrencyUnit.EUR);//TODO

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
