package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationRoleBaseRole {
    READ("read"),
    TRIAGE("triage"),
    MODERATE("moderate"),
    WRITE("write"),
    MAINTAIN("maintain"),
    ADMIN("admin"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationRoleBaseRole> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationRoleBaseRole.class, GitHubOrganizationRoleBaseRole::value);

    private final String value;

    GitHubOrganizationRoleBaseRole(final String value) {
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
    public static GitHubOrganizationRoleBaseRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
