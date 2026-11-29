package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationMembersListRole {
    ALL("all"),
    ADMIN("admin"),
    MEMBER("member");

    private static final EnumUtils.ValueIndex<GitHubOrganizationMembersListRole> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationMembersListRole.class, GitHubOrganizationMembersListRole::value);

    private final String value;

    GitHubOrganizationMembersListRole(final String value) {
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
    public static GitHubOrganizationMembersListRole of(final String value) {
        return VALUE_INDEX.require(value, "organization members list role");
    }
}
