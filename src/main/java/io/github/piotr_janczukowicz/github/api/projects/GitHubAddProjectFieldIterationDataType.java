package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubAddProjectFieldIterationDataType {
    ITERATION("iteration");

    private static final EnumUtils.ValueIndex<GitHubAddProjectFieldIterationDataType> VALUE_INDEX = EnumUtils.index(
            GitHubAddProjectFieldIterationDataType.class, GitHubAddProjectFieldIterationDataType::value);

    private final String value;

    GitHubAddProjectFieldIterationDataType(final String value) {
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
    public static GitHubAddProjectFieldIterationDataType of(final String value) {
        return VALUE_INDEX.require(value, "add project field iteration data type");
    }
}
