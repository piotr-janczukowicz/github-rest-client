package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecretScanningCustomPatternSort {
    CREATED("created"),
    UPDATED("updated"),
    NAME("name");

    private static final EnumUtils.ValueIndex<GitHubSecretScanningCustomPatternSort> VALUE_INDEX =
            EnumUtils.index(GitHubSecretScanningCustomPatternSort.class, GitHubSecretScanningCustomPatternSort::value);

    private final String value;

    GitHubSecretScanningCustomPatternSort(final String value) {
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
    public static GitHubSecretScanningCustomPatternSort of(final String value) {
        return VALUE_INDEX.require(value, "secret scanning custom pattern sort");
    }
}
