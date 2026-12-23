package com.workit.crawl.coolblue.common;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class StringUtilsExtension {

    public static String fromPattern(final Pattern pattern,
                                     final String text) {
        return fromPattern(pattern, text, 1);
    }

    public static String fromPattern(final Pattern pattern,
                                     final String text,
                                     final int group) {
        if (pattern == null || isBlank(text) || group < 0)
            return null;

        Matcher matcher = pattern.matcher(text);
        return matcher.find() ?
                matcher.group(group) :
                null;
    }
}
