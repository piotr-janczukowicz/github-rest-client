package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubUpdateUserIssueFieldVisibility {
    RESTRICTED("restricted"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubUpdateUserIssueFieldVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubUpdateUserIssueFieldVisibility.class, GitHubUpdateUserIssueFieldVisibility::value);

    private final String value;

    GitHubUpdateUserIssueFieldVisibility(final String value) {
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
    public static GitHubUpdateUserIssueFieldVisibility of(final String value) {
        return VALUE_INDEX.require(value, "update user issue field visibility");
    }
}
