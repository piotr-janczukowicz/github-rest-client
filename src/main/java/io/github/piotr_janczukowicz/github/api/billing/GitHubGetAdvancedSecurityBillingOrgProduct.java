package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubGetAdvancedSecurityBillingOrgProduct {
    CODE_SECURITY("code_security"),
    SECRET_PROTECTION("secret_protection");

    private static final EnumUtils.ValueIndex<GitHubGetAdvancedSecurityBillingOrgProduct> VALUE_INDEX = EnumUtils.index(
            GitHubGetAdvancedSecurityBillingOrgProduct.class, GitHubGetAdvancedSecurityBillingOrgProduct::value);

    private final String value;

    GitHubGetAdvancedSecurityBillingOrgProduct(final String value) {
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
    public static GitHubGetAdvancedSecurityBillingOrgProduct of(final String value) {
        return VALUE_INDEX.require(value, "get advanced security billing org product");
    }
}
