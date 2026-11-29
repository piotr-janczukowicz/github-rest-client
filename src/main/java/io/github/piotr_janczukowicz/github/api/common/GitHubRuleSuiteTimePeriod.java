package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRuleSuiteTimePeriod {
    HOUR("hour"),
    DAY("day"),
    WEEK("week"),
    MONTH("month");

    private static final EnumUtils.ValueIndex<GitHubRuleSuiteTimePeriod> VALUE_INDEX =
            EnumUtils.index(GitHubRuleSuiteTimePeriod.class, GitHubRuleSuiteTimePeriod::value);

    private final String value;

    GitHubRuleSuiteTimePeriod(final String value) {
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
    public static GitHubRuleSuiteTimePeriod of(final String value) {
        return VALUE_INDEX.require(value, "rule suite time period");
    }
}
