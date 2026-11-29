package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCustomPropertyValuesEditableBy {
    ORG_ACTORS("org_actors"),
    ORG_AND_REPO_ACTORS("org_and_repo_actors"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCustomPropertyValuesEditableBy> VALUE_INDEX =
            EnumUtils.index(GitHubCustomPropertyValuesEditableBy.class, GitHubCustomPropertyValuesEditableBy::value);

    private final String value;

    GitHubCustomPropertyValuesEditableBy(final String value) {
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
    public static GitHubCustomPropertyValuesEditableBy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
