package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListMilestonesSort {
    DUE_ON("due_on"),
    COMPLETENESS("completeness");

    private static final EnumUtils.ValueIndex<GitHubListMilestonesSort> VALUE_INDEX =
            EnumUtils.index(GitHubListMilestonesSort.class, GitHubListMilestonesSort::value);

    private final String value;

    GitHubListMilestonesSort(final String value) {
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
    public static GitHubListMilestonesSort of(final String value) {
        return VALUE_INDEX.require(value, "list milestones sort");
    }
}
