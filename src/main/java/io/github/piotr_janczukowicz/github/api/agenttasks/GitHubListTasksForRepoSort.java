package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubListTasksForRepoSort {
    UPDATED_AT("updated_at"),
    CREATED_AT("created_at");

    private static final EnumUtils.ValueIndex<GitHubListTasksForRepoSort> VALUE_INDEX =
            EnumUtils.index(GitHubListTasksForRepoSort.class, GitHubListTasksForRepoSort::value);

    private final String value;

    GitHubListTasksForRepoSort(final String value) {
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
    public static GitHubListTasksForRepoSort of(final String value) {
        return VALUE_INDEX.require(value, "list tasks for repo sort");
    }
}
