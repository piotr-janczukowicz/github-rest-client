package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationSecurityProductEnablement {
    ENABLE_ALL("enable_all"),
    DISABLE_ALL("disable_all");

    private static final EnumUtils.ValueIndex<GitHubOrganizationSecurityProductEnablement> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationSecurityProductEnablement.class,
                    GitHubOrganizationSecurityProductEnablement::value);

    private final String value;

    GitHubOrganizationSecurityProductEnablement(final String value) {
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
    public static GitHubOrganizationSecurityProductEnablement of(final String value) {
        return VALUE_INDEX.require(value, "organization security product enablement");
    }
}
