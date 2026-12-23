package com.workit.crawl.coolblue.common;

import com.workit.crawl.api.model.control.Target;
import com.workit.crawl.api.service.JobContext;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import static org.apache.commons.lang3.StringUtils.equalsIgnoreCase;

public class JobContextReader {
    public static final String IS_NEED_TO_SOLVE_CHALLENGE_KEY = "IS_NEED_TO_SOLVE_CHALLENGE";
    public static final String HEADLESS_SERVICE_URL_KEY = "HEADLESS_SERVICE_URL";
    public static final String HEADLESS_SERVICE_PORT_KEY = "HEADLESS_SERVICE_PORT";
    public static final String POSTCODE_KEY = "POSTCODE";
    public static final String SUBURB_KEY = "SUBURB";
    public static final String REGION_KEY = "REGION";
    public static final String REGION_ID_KEY = "REGION_ID";
    public static final String ATLAS_ID_KEY = "ATLAS_ID";
    public static final String SKIP_VARIANT_KEY = "SKIP_VARIANT";
    public static final String BRAND_FILTER = "BRAND_FILTER";

    private final boolean isNeedToSolveChallenge;
    private final String headlessServiceUrl;
    private final int headlessServicePort;
    private final String postcode;
    private final String suburb;
    private final String region;
    private final String regionId;
    private final String atlasId;
    private final boolean skipVariant;
    private final String brandFilter;

    public JobContextReader(Map<String, String> parameters) {
        if (parameters == null || parameters.isEmpty()) {
            isNeedToSolveChallenge = false;
            headlessServiceUrl = null;
            headlessServicePort = 0;
            postcode = null;
            suburb = null;
            region = null;
            regionId = null;
            atlasId = null;
            skipVariant = false;
            brandFilter = null;
        } else {
            isNeedToSolveChallenge = parseBoolean(parameters, IS_NEED_TO_SOLVE_CHALLENGE_KEY);
            headlessServiceUrl = parameters.get(HEADLESS_SERVICE_URL_KEY);
            headlessServicePort = parseInt(parameters, HEADLESS_SERVICE_PORT_KEY, 0);
            postcode = parameters.get(POSTCODE_KEY);
            suburb = parameters.get(SUBURB_KEY);
            region = parameters.get(REGION_KEY);
            regionId = parameters.get(REGION_ID_KEY);
            atlasId = parameters.get(ATLAS_ID_KEY);
            skipVariant = parseBoolean(parameters, SKIP_VARIANT_KEY);
            brandFilter = parameters.get(BRAND_FILTER);
        }

    }

    public boolean isNeedToSolveChallenge() {
        return isNeedToSolveChallenge;
    }

    public String getHeadlessServiceUrl() {
        return headlessServiceUrl;
    }

    public int getHeadlessServicePort() {
        return headlessServicePort;
    }

    public String getPostcode() {
        return postcode;
    }

    public String getSuburb() {
        return suburb;
    }

    public String getRegion() {
        return region;
    }

    public String getRegionId() {
        return regionId;
    }

    public String getAtlasId() {
        return atlasId;
    }

    public boolean isSkipVariant() {
        return skipVariant;
    }

    private boolean parseBoolean(Map<String, String> parameters, String key) {
        return parseBoolean(parameters, key, false);
    }

    private boolean parseBoolean(Map<String, String> parameters, String key, boolean defaultValue) {
        if (!parameters.containsKey(key))
            return defaultValue;
        String parameterValue = parameters.get(key);
        return equalsIgnoreCase("true", parameterValue);
    }

    private int parseInt(Map<String, String> parameters, String key, int defaultValue) {
        String parameterValue = parameters.get(key);
        try {
            return Integer.parseInt(parameterValue);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static Map<String, String> getAllParameters(final JobContext jobContext, final Target target) {

        Map<String, String> jobContextParams = jobContext != null ? jobContext.getJobParameters() : new HashMap<>();
        Map<String, String> targetParams = target != null ? target.getParameters() : new HashMap<>();

        Map<String, String> finalParams = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        finalParams.putAll(jobContextParams);
        finalParams.putAll(targetParams);

        return finalParams;
    }

    public String getBrandFilter() {
        return brandFilter;
    }
}
