package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryActivityTimePeriod {
    DAY("day"),
    WEEK("week"),
    MONTH("month"),
    QUARTER("quarter"),
    YEAR("year");

    private static final EnumUtils.ValueIndex<GitHubRepositoryActivityTimePeriod> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryActivityTimePeriod.class, GitHubRepositoryActivityTimePeriod::value);

    private final String value;

    GitHubRepositoryActivityTimePeriod(final String value) {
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
    public static GitHubRepositoryActivityTimePeriod of(final String value) {
        return VALUE_INDEX.require(value, "repository activity time period");
    }
}
