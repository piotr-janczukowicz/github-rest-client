package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertSort {
    CREATED("created"),
    UPDATED("updated"),
    EPSS_PERCENTAGE("epss_percentage");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertSort> VALUE_INDEX =
            EnumUtils.index(GitHubDependabotAlertSort.class, GitHubDependabotAlertSort::value);

    private final String value;

    GitHubDependabotAlertSort(final String value) {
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
    public static GitHubDependabotAlertSort of(final String value) {
        return VALUE_INDEX.require(value, "dependabot alert sort");
    }
}
