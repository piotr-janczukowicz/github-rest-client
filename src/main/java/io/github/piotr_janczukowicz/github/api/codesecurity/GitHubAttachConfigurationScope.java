package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubAttachConfigurationScope {
    ALL("all"),
    ALL_WITHOUT_CONFIGURATIONS("all_without_configurations"),
    PUBLIC("public"),
    PRIVATE_OR_INTERNAL("private_or_internal"),
    SELECTED("selected");

    private static final EnumUtils.ValueIndex<GitHubAttachConfigurationScope> VALUE_INDEX =
            EnumUtils.index(GitHubAttachConfigurationScope.class, GitHubAttachConfigurationScope::value);

    private final String value;

    GitHubAttachConfigurationScope(final String value) {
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
    public static GitHubAttachConfigurationScope of(final String value) {
        return VALUE_INDEX.require(value, "attach configuration scope");
    }
}
