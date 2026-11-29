package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCreateUserIssueFieldVisibility {
    RESTRICTED("restricted"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubCreateUserIssueFieldVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubCreateUserIssueFieldVisibility.class, GitHubCreateUserIssueFieldVisibility::value);

    private final String value;

    GitHubCreateUserIssueFieldVisibility(final String value) {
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
    public static GitHubCreateUserIssueFieldVisibility of(final String value) {
        return VALUE_INDEX.require(value, "create user issue field visibility");
    }
}
