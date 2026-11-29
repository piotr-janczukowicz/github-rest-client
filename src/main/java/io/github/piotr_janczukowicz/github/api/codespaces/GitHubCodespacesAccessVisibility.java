package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@Deprecated
public enum GitHubCodespacesAccessVisibility {
    DISABLED("disabled"),
    SELECTED_MEMBERS("selected_members"),
    ALL_MEMBERS("all_members"),
    ALL_MEMBERS_AND_OUTSIDE_COLLABORATORS("all_members_and_outside_collaborators");

    private static final EnumUtils.ValueIndex<GitHubCodespacesAccessVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubCodespacesAccessVisibility.class, GitHubCodespacesAccessVisibility::value);

    private final String value;

    GitHubCodespacesAccessVisibility(final String value) {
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
    public static GitHubCodespacesAccessVisibility of(final String value) {
        return VALUE_INDEX.require(value, "codespaces access visibility");
    }
}
