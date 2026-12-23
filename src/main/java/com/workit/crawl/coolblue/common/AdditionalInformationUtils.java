package com.workit.crawl.coolblue.common;

import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.storage.configuration.targets.ToCrawlAdditionalInformations;
import com.workit.crawl.storage.configuration.targets.ToCrawlValue;

import java.util.Map;

import static org.apache.http.util.TextUtils.isBlank;
import static org.springframework.util.CollectionUtils.isEmpty;

public final class AdditionalInformationUtils {

    public static void addAdditionalInformation(final Target target,
                                                final String key,
                                                final Object additionalInformation) {
        if (target == null || isBlank(key) || additionalInformation == null)
            return;

        ToCrawlAdditionalInformations toCrawlAdditionalInformations = target.getToCrawlAdditionalInformations();
        if (toCrawlAdditionalInformations == null)
            toCrawlAdditionalInformations = new ToCrawlAdditionalInformations();

        toCrawlAdditionalInformations.addInformation(key, buildToCrawlValue(additionalInformation));

        target.setToCrawlAdditionalInformations(toCrawlAdditionalInformations);
    }

    public static String getStringAdditionalInformation(final Target target,
                                                        final String key) {
        final ToCrawlValue toCrawlValue = getToCrawlValue(target, key);

        return toCrawlValue == null ?
                null :
                toCrawlValue.getStringValue();
    }

    private static ToCrawlValue getToCrawlValue(final Target target,
                                                final String key) {
        if (target == null || isBlank(key))
            return null;

        final ToCrawlAdditionalInformations toCrawlAdditionalInformations = target.getToCrawlAdditionalInformations();
        if (toCrawlAdditionalInformations == null)
            return null;

        final Map<String, ToCrawlValue> values = toCrawlAdditionalInformations.getValues();

        return isEmpty(values) ?
                null :
                values.get(key);
    }

    private static ToCrawlValue buildToCrawlValue(final Object additionalInformation) {
        if (additionalInformation instanceof String)
            return new ToCrawlValue((String) additionalInformation);

        if (additionalInformation instanceof ToCrawlAdditionalInformations)
            return new ToCrawlValue((ToCrawlAdditionalInformations) additionalInformation);

        throw new RuntimeException("Unknown additional information type [" + additionalInformation.getClass().getName() + "]");
    }
}
