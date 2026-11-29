package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListPullRequestsSort {
    CREATED("created"),
    UPDATED("updated"),
    POPULARITY("popularity"),
    LONG_RUNNING("long-running");

    private static final EnumUtils.ValueIndex<GitHubListPullRequestsSort> VALUE_INDEX =
            EnumUtils.index(GitHubListPullRequestsSort.class, GitHubListPullRequestsSort::value);

    private final String value;

    GitHubListPullRequestsSort(final String value) {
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
    public static GitHubListPullRequestsSort of(final String value) {
        return VALUE_INDEX.require(value, "list pull requests sort");
    }
}
