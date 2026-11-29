package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitHubOrganizationSecurityProductQuerySuite {
    DEFAULT("default"),
    EXTENDED("extended");

    private static final EnumUtils.ValueIndex<GitHubOrganizationSecurityProductQuerySuite> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationSecurityProductQuerySuite.class,
                    GitHubOrganizationSecurityProductQuerySuite::value);

    private final String value;

    GitHubOrganizationSecurityProductQuerySuite(final String value) {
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
    public static GitHubOrganizationSecurityProductQuerySuite of(final String value) {
        return VALUE_INDEX.require(value, "organization security product query suite");
    }
}
