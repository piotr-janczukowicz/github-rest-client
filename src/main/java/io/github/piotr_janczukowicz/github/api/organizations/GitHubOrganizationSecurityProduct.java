package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationSecurityProduct {
    DEPENDENCY_GRAPH("dependency_graph"),
    DEPENDABOT_ALERTS("dependabot_alerts"),
    DEPENDABOT_SECURITY_UPDATES("dependabot_security_updates"),
    ADVANCED_SECURITY("advanced_security"),
    CODE_SCANNING_DEFAULT_SETUP("code_scanning_default_setup"),
    SECRET_SCANNING("secret_scanning"),
    SECRET_SCANNING_PUSH_PROTECTION("secret_scanning_push_protection");

    private static final EnumUtils.ValueIndex<GitHubOrganizationSecurityProduct> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationSecurityProduct.class, GitHubOrganizationSecurityProduct::value);

    private final String value;

    GitHubOrganizationSecurityProduct(final String value) {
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
    public static GitHubOrganizationSecurityProduct of(final String value) {
        return VALUE_INDEX.require(value, "organization security product");
    }
}
