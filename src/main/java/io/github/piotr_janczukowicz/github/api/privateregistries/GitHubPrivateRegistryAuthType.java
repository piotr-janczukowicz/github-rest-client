package io.github.piotr_janczukowicz.github.api.privateregistries;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPrivateRegistryAuthType {
    TOKEN("token"),
    USERNAME_PASSWORD("username_password"),
    OIDC_AZURE("oidc_azure"),
    OIDC_AWS("oidc_aws"),
    OIDC_JFROG("oidc_jfrog"),
    OIDC_CLOUDSMITH("oidc_cloudsmith"),
    OIDC_GCP("oidc_gcp"),
    ANONYMOUS("anonymous"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPrivateRegistryAuthType> VALUE_INDEX =
            EnumUtils.index(GitHubPrivateRegistryAuthType.class, GitHubPrivateRegistryAuthType::value);

    private final String value;

    GitHubPrivateRegistryAuthType(final String value) {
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
    public static GitHubPrivateRegistryAuthType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
