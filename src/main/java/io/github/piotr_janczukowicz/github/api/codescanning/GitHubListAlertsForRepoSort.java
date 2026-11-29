package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListAlertsForRepoSort {
    CREATED("created"),
    UPDATED("updated");

    private static final EnumUtils.ValueIndex<GitHubListAlertsForRepoSort> VALUE_INDEX =
            EnumUtils.index(GitHubListAlertsForRepoSort.class, GitHubListAlertsForRepoSort::value);

    private final String value;

    GitHubListAlertsForRepoSort(final String value) {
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
    public static GitHubListAlertsForRepoSort of(final String value) {
        return VALUE_INDEX.require(value, "list alerts for repo sort");
    }
}
