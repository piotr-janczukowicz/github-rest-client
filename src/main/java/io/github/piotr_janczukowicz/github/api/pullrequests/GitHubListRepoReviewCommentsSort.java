package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListRepoReviewCommentsSort {
    CREATED("created"),
    UPDATED("updated"),
    CREATED_AT("created_at");

    private static final EnumUtils.ValueIndex<GitHubListRepoReviewCommentsSort> VALUE_INDEX =
            EnumUtils.index(GitHubListRepoReviewCommentsSort.class, GitHubListRepoReviewCommentsSort::value);

    private final String value;

    GitHubListRepoReviewCommentsSort(final String value) {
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
    public static GitHubListRepoReviewCommentsSort of(final String value) {
        return VALUE_INDEX.require(value, "list repo review comments sort");
    }
}
