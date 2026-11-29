package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListPullReviewCommentsSort {
    CREATED("created"),
    UPDATED("updated");

    private static final EnumUtils.ValueIndex<GitHubListPullReviewCommentsSort> VALUE_INDEX =
            EnumUtils.index(GitHubListPullReviewCommentsSort.class, GitHubListPullReviewCommentsSort::value);

    private final String value;

    GitHubListPullReviewCommentsSort(final String value) {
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
    public static GitHubListPullReviewCommentsSort of(final String value) {
        return VALUE_INDEX.require(value, "list pull review comments sort");
    }
}
