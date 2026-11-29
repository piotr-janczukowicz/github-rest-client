package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
@Deprecated
public enum GitHubEnterpriseTokenInventoryItemType {
    CREDENTIAL("credential"),
    TOKEN_ISSUER_PRINCIPAL("token_issuer_principal"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseTokenInventoryItemType> VALUE_INDEX = EnumUtils.index(
            GitHubEnterpriseTokenInventoryItemType.class, GitHubEnterpriseTokenInventoryItemType::value);

    private final String value;

    GitHubEnterpriseTokenInventoryItemType(final String value) {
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
    public static GitHubEnterpriseTokenInventoryItemType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
