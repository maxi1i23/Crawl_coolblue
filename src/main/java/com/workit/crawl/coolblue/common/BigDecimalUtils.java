package com.workit.crawl.coolblue.common;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.apache.commons.lang3.StringUtils.*;

public final class BigDecimalUtils {

    public static BigDecimal toBigDecimal(final String value,
                                          final int scale,
                                          final RoundingMode roundingMode) {
        final BigDecimal bigDecimal = toBigDecimal(value);

        return bigDecimal == null ?
                null :
                bigDecimal.setScale(scale, roundingMode);
    }

    public static BigDecimal toBigDecimal(final String value) {

        if (isBlank(value))
            return null;

        String cleanedNumber = removePattern(value, "[^\\d,.-]");

        if (isBlank(cleanedNumber))
            throw new RuntimeException("Unable to parse [" + value + "] as number");
        cleanedNumber = cleanedNumber.replaceAll(",\\s*-", ",00");
        cleanedNumber = cleanedNumber.replace(".", "");
        cleanedNumber = cleanedNumber.replace(",", ".");

        try {
            return new BigDecimal(cleanedNumber);
        } catch (NumberFormatException exception) {
            throw new RuntimeException(
                    "Unable to parse [" + value + "] as number",
                    exception
            );
        }
    }

    public static Long toLong(final BigDecimal bigDecimal){
        return bigDecimal == null ?
                null :
                bigDecimal.longValue();
    }
}
