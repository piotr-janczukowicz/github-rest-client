package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubEnabledOrganizations {
    ALL("all"),
    NONE("none"),
    SELECTED("selected"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnabledOrganizations> VALUE_INDEX =
            EnumUtils.index(GitHubEnabledOrganizations.class, GitHubEnabledOrganizations::value);

    private final String value;

    GitHubEnabledOrganizations(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubEnabledOrganizations of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
