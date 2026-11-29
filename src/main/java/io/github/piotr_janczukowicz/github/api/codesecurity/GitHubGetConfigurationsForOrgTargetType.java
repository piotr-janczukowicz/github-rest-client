package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubGetConfigurationsForOrgTargetType {
    GLOBAL("global"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubGetConfigurationsForOrgTargetType> VALUE_INDEX = EnumUtils.index(
            GitHubGetConfigurationsForOrgTargetType.class, GitHubGetConfigurationsForOrgTargetType::value);

    private final String value;

    GitHubGetConfigurationsForOrgTargetType(final String value) {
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
    public static GitHubGetConfigurationsForOrgTargetType of(final String value) {
        return VALUE_INDEX.require(value, "get configurations for org target type");
    }
}
