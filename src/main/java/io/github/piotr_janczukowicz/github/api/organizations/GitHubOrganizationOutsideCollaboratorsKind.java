package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationOutsideCollaboratorsKind {
    TWO_FA_DISABLED("2fa_disabled"),
    TWO_FA_INSECURE("2fa_insecure"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubOrganizationOutsideCollaboratorsKind> VALUE_INDEX = EnumUtils.index(
            GitHubOrganizationOutsideCollaboratorsKind.class, GitHubOrganizationOutsideCollaboratorsKind::value);

    private final String value;

    GitHubOrganizationOutsideCollaboratorsKind(final String value) {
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
    public static GitHubOrganizationOutsideCollaboratorsKind of(final String value) {
        return VALUE_INDEX.require(value, "organization outside collaborators kind");
    }
}
