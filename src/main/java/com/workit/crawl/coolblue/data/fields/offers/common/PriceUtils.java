package com.workit.crawl.coolblue.data.fields.offers.common;

import com.google.common.collect.Sets;
import com.workit.crawl.api.model.price.Price;
import com.workit.crawl.api.model.price.PriceSpecification;
import com.workit.crawl.api.model.price.special.SpecialPrice;
import com.workit.crawl.api.model.price.special.SpecialPriceFactory;
import org.joda.money.CurrencyUnit;

import java.math.BigDecimal;

import static com.workit.crawl.api.model.price.special.SpecialPriceFactory.buildSpecialPrice;

public final class PriceUtils {

    public static Price toPrice(final BigDecimal number,
                                final CurrencyUnit currencyUnit){
        return number == null ?
                null :
                new Price(number, currencyUnit);
    }

    public static PriceSpecification toPriceSpecification(final BigDecimal number,
                                                          final CurrencyUnit currencyUnit){
        return number == null ?
                null :
                new PriceSpecification(toPrice(number, currencyUnit));
    }

    public static PriceSpecification toSpecialPrice(final BigDecimal number,
                                                    final CurrencyUnit currencyUnit,
                                                    final SpecialPriceFactory.SpecialPriceType specialPriceType){
        if (number == null)
            return null;

        final SpecialPrice wasPrice = buildSpecialPrice(specialPriceType, currencyUnit)
                .withCurrencyUnit(currencyUnit)
                .withPrice(toPrice(number, currencyUnit));

        final PriceSpecification priceSpecification = new PriceSpecification();
        priceSpecification.setSpecialPrices(Sets.newHashSet(wasPrice));
        return priceSpecification;
    }

    public static BigDecimal priceToBigDecimal(final Price price){
        return price == null ?
                null :
                price.getAmount();
    }
}
