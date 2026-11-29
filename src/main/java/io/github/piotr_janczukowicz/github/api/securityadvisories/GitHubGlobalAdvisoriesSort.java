package io.github.piotr_janczukowicz.github.api.securityadvisories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubGlobalAdvisoriesSort {
    UPDATED("updated"),
    PUBLISHED("published"),
    EPSS_PERCENTAGE("epss_percentage"),
    EPSS_PERCENTILE("epss_percentile");

    private static final EnumUtils.ValueIndex<GitHubGlobalAdvisoriesSort> VALUE_INDEX =
            EnumUtils.index(GitHubGlobalAdvisoriesSort.class, GitHubGlobalAdvisoriesSort::value);

    private final String value;

    GitHubGlobalAdvisoriesSort(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubGlobalAdvisoriesSort of(final String value) {
        return VALUE_INDEX.require(value, "global advisories sort");
    }
}
