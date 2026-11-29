package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationAuthenticatedMembershipState {
    ACTIVE("active");

    private static final EnumUtils.ValueIndex<GitHubOrganizationAuthenticatedMembershipState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationAuthenticatedMembershipState.class,
                    GitHubOrganizationAuthenticatedMembershipState::value);

    private final String value;

    GitHubOrganizationAuthenticatedMembershipState(final String value) {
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
    public static GitHubOrganizationAuthenticatedMembershipState of(final String value) {
        return VALUE_INDEX.require(value, "organization authenticated membership state");
    }
}
