package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubListPreReceiveHooksForRepoSort {
    CREATED("created"),
    UPDATED("updated"),
    NAME("name");

    private static final EnumUtils.ValueIndex<GitHubListPreReceiveHooksForRepoSort> VALUE_INDEX =
            EnumUtils.index(GitHubListPreReceiveHooksForRepoSort.class, GitHubListPreReceiveHooksForRepoSort::value);

    private final String value;

    GitHubListPreReceiveHooksForRepoSort(final String value) {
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
    public static GitHubListPreReceiveHooksForRepoSort of(final String value) {
        return VALUE_INDEX.require(value, "list pre receive hooks for repo sort");
    }
}
