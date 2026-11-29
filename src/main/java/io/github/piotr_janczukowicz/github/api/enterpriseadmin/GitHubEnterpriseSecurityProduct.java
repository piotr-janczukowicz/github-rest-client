package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@Deprecated
public enum GitHubEnterpriseSecurityProduct {
    ADVANCED_SECURITY("advanced_security"),
    ADVANCED_SECURITY_USER_NAMESPACE("advanced_security_user_namespace"),
    DEPENDABOT_ALERTS("dependabot_alerts"),
    SECRET_SCANNING("secret_scanning"),
    SECRET_SCANNING_PUSH_PROTECTION("secret_scanning_push_protection"),
    SECRET_SCANNING_NON_PROVIDER_PATTERNS("secret_scanning_non_provider_patterns");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseSecurityProduct> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseSecurityProduct.class, GitHubEnterpriseSecurityProduct::value);

    private final String value;

    GitHubEnterpriseSecurityProduct(final String value) {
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
    public static GitHubEnterpriseSecurityProduct of(final String value) {
        return VALUE_INDEX.require(value, "enterprise security product");
    }
}
