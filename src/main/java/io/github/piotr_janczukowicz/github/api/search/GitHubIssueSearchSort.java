package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueSearchSort {
    COMMENTS("comments"),
    REACTIONS("reactions"),
    REACTIONS_PLUS_ONE("reactions-+1"),
    REACTIONS_MINUS_ONE("reactions--1"),
    REACTIONS_SMILE("reactions-smile"),
    REACTIONS_THINKING_FACE("reactions-thinking_face"),
    REACTIONS_HEART("reactions-heart"),
    REACTIONS_TADA("reactions-tada"),
    INTERACTIONS("interactions"),
    CREATED("created"),
    UPDATED("updated");

    private static final EnumUtils.ValueIndex<GitHubIssueSearchSort> VALUE_INDEX =
            EnumUtils.index(GitHubIssueSearchSort.class, GitHubIssueSearchSort::value);

    private final String value;

    GitHubIssueSearchSort(final String value) {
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
    public static GitHubIssueSearchSort of(final String value) {
        return VALUE_INDEX.require(value, "issue search sort");
    }
}
