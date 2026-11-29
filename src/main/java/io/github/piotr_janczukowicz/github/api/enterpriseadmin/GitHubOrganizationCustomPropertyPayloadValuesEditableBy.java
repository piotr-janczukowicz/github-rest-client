package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubOrganizationCustomPropertyPayloadValuesEditableBy {
    ENTERPRISE_ACTORS("enterprise_actors"),
    ENTERPRISE_AND_ORG_ACTORS("enterprise_and_org_actors");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCustomPropertyPayloadValuesEditableBy> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCustomPropertyPayloadValuesEditableBy.class,
                    GitHubOrganizationCustomPropertyPayloadValuesEditableBy::value);

    private final String value;

    GitHubOrganizationCustomPropertyPayloadValuesEditableBy(final String value) {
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
    public static GitHubOrganizationCustomPropertyPayloadValuesEditableBy of(final String value) {
        return VALUE_INDEX.require(value, "organization custom property payload values editable by");
    }
}
