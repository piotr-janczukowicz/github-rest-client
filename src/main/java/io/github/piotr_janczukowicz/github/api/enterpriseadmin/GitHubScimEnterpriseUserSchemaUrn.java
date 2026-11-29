package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubScimEnterpriseUserSchemaUrn {
    USER("urn:ietf:params:scim:schemas:core:2.0:User");

    private static final EnumUtils.ValueIndex<GitHubScimEnterpriseUserSchemaUrn> VALUE_INDEX =
            EnumUtils.index(GitHubScimEnterpriseUserSchemaUrn.class, GitHubScimEnterpriseUserSchemaUrn::value);

    private final String value;

    GitHubScimEnterpriseUserSchemaUrn(final String value) {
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
    public static GitHubScimEnterpriseUserSchemaUrn of(final String value) {
        return VALUE_INDEX.require(value, "scim enterprise user schema urn");
    }
}
