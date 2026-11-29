package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubAmazonS3OidcConfigAuthenticationType {
    OIDC("oidc");

    private static final EnumUtils.ValueIndex<GitHubAmazonS3OidcConfigAuthenticationType> VALUE_INDEX = EnumUtils.index(
            GitHubAmazonS3OidcConfigAuthenticationType.class, GitHubAmazonS3OidcConfigAuthenticationType::value);

    private final String value;

    GitHubAmazonS3OidcConfigAuthenticationType(final String value) {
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
    public static GitHubAmazonS3OidcConfigAuthenticationType of(final String value) {
        return VALUE_INDEX.require(value, "amazon s3 oidc config authentication type");
    }
}
