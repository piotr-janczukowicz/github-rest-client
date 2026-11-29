package io.github.piotr_janczukowicz.github.api.privateregistries;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPrivateRegistryVisibility {
    ALL("all"),
    PRIVATE("private"),
    SELECTED("selected"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPrivateRegistryVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubPrivateRegistryVisibility.class, GitHubPrivateRegistryVisibility::value);

    private final String value;

    GitHubPrivateRegistryVisibility(final String value) {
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
    public static GitHubPrivateRegistryVisibility of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
