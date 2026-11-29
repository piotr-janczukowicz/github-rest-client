package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationMembersAllowedRepositoryCreationType {
    ALL("all"),
    PRIVATE("private"),
    NONE("none");

    private static final EnumUtils.ValueIndex<GitHubOrganizationMembersAllowedRepositoryCreationType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationMembersAllowedRepositoryCreationType.class,
                    GitHubOrganizationMembersAllowedRepositoryCreationType::value);

    private final String value;

    GitHubOrganizationMembersAllowedRepositoryCreationType(final String value) {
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
    public static GitHubOrganizationMembersAllowedRepositoryCreationType of(final String value) {
        return VALUE_INDEX.require(value, "organization members allowed repository creation type");
    }
}
