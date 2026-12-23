package com.workit.crawl.coolblue.plugins;

import com.workit.crawl.api.engine.AbstractAction;
import com.workit.crawl.api.logging.CrawlLog;
import com.workit.crawl.api.logging.ExceptionLog;
import com.workit.crawl.api.model.discovery.ToCrawl;
import com.workit.crawl.api.model.offer.BreadCrumb;
import com.workit.crawl.api.model.offer.OfferSpecification;
import com.workit.crawl.testing.CrawlTester;
import com.workit.crawl.testing.conf.CrawlTesterConfig;
import com.workit.crawl.testing.exceptions.TestException;
import com.workit.test.IntegrationTest;
import org.joda.money.CurrencyUnit;
import org.junit.Before;
import org.junit.experimental.categories.Category;
import org.springframework.test.context.ContextConfiguration;

import javax.inject.Inject;
import java.util.List;

@ContextConfiguration(classes = {CrawlTesterConfig.class})
@Category(IntegrationTest.class)
public abstract class ActionIntegrationTest {
    private final Class<? extends AbstractAction> action;
    private final CurrencyUnit currencyUnit;

    List<CrawlLog> exceptions;
    List<ToCrawl> toCrawls;
    List<BreadCrumb> breadCrumbs;
    List<OfferSpecification> offerSpecifications;

    @Inject
    CrawlTester tester;

    ActionIntegrationTest(final Class<? extends AbstractAction> action,
                          final CurrencyUnit currencyUnit) {
        this.action = action;
        this.currencyUnit = currencyUnit;
    }

    @Before
    public void setUp() throws Exception {
        tester.clear();
    }

    void connect(final String url) throws TestException {
        tester.clear();

        tester.testAction(action, url, currencyUnit);

        getData();
    }

    void loadHtmlFile(final String filePath,
                      final String baseUrl) throws TestException {
        tester.clear();
        tester.setConnectToRemotePage(false);
        tester.replaceUrlWithFile(baseUrl, filePath);

        tester.testAction(action, baseUrl, currencyUnit);

        getData();
    }

    private void getData() {
        exceptions = tester.getLogListByType(ExceptionLog.class);
        toCrawls = tester.getToCrawlList();
        breadCrumbs = tester.getBreadCrumbs();
        offerSpecifications = tester.getOfferSpecifications();
    }
}
