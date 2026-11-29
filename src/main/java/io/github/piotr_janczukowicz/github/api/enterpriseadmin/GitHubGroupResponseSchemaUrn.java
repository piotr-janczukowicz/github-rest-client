package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubGroupResponseSchemaUrn {
    GROUP("urn:ietf:params:scim:schemas:core:2.0:Group"),
    LIST_RESPONSE("urn:ietf:params:scim:api:messages:2.0:ListResponse"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubGroupResponseSchemaUrn> VALUE_INDEX =
            EnumUtils.index(GitHubGroupResponseSchemaUrn.class, GitHubGroupResponseSchemaUrn::value);

    private final String value;

    GitHubGroupResponseSchemaUrn(final String value) {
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
    public static GitHubGroupResponseSchemaUrn of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
