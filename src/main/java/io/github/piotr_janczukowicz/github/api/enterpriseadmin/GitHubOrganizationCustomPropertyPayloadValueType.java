package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubOrganizationCustomPropertyPayloadValueType {
    STRING("string"),
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    TRUE_FALSE("true_false"),
    URL("url");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCustomPropertyPayloadValueType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCustomPropertyPayloadValueType.class,
                    GitHubOrganizationCustomPropertyPayloadValueType::value);

    private final String value;

    GitHubOrganizationCustomPropertyPayloadValueType(final String value) {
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
    public static GitHubOrganizationCustomPropertyPayloadValueType of(final String value) {
        return VALUE_INDEX.require(value, "organization custom property payload value type");
    }
}
