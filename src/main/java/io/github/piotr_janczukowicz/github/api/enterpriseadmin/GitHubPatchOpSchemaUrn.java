package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubPatchOpSchemaUrn {
    PATCH_OP("urn:ietf:params:scim:api:messages:2.0:PatchOp");

    private static final EnumUtils.ValueIndex<GitHubPatchOpSchemaUrn> VALUE_INDEX =
            EnumUtils.index(GitHubPatchOpSchemaUrn.class, GitHubPatchOpSchemaUrn::value);

    private final String value;

    GitHubPatchOpSchemaUrn(final String value) {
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
    public static GitHubPatchOpSchemaUrn of(final String value) {
        return VALUE_INDEX.require(value, "patch op schema urn");
    }
}
