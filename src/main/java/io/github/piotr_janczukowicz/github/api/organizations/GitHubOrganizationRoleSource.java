package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationRoleSource {
    ORGANIZATION("Organization"),
    ENTERPRISE("Enterprise"),
    PREDEFINED("Predefined"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationRoleSource> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationRoleSource.class, GitHubOrganizationRoleSource::value);

    private final String value;

    GitHubOrganizationRoleSource(final String value) {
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
    public static GitHubOrganizationRoleSource of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
