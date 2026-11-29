package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUserSearchSort {
    FOLLOWERS("followers"),
    REPOSITORIES("repositories"),
    JOINED("joined");

    private static final EnumUtils.ValueIndex<GitHubUserSearchSort> VALUE_INDEX =
            EnumUtils.index(GitHubUserSearchSort.class, GitHubUserSearchSort::value);

    private final String value;

    GitHubUserSearchSort(final String value) {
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
    public static GitHubUserSearchSort of(final String value) {
        return VALUE_INDEX.require(value, "user search sort");
    }
}
