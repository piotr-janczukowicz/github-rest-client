package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubOrganizationCustomPropertyValuesEditableBy {
    ENTERPRISE_ACTORS("enterprise_actors"),
    ENTERPRISE_AND_ORG_ACTORS("enterprise_and_org_actors"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCustomPropertyValuesEditableBy> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCustomPropertyValuesEditableBy.class,
                    GitHubOrganizationCustomPropertyValuesEditableBy::value);

    private final String value;

    GitHubOrganizationCustomPropertyValuesEditableBy(final String value) {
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
    public static GitHubOrganizationCustomPropertyValuesEditableBy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
