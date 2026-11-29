package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubAmazonS3AccessKeysConfigAuthenticationType {
    ACCESS_KEYS("access_keys");

    private static final EnumUtils.ValueIndex<GitHubAmazonS3AccessKeysConfigAuthenticationType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubAmazonS3AccessKeysConfigAuthenticationType.class,
                    GitHubAmazonS3AccessKeysConfigAuthenticationType::value);

    private final String value;

    GitHubAmazonS3AccessKeysConfigAuthenticationType(final String value) {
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
    public static GitHubAmazonS3AccessKeysConfigAuthenticationType of(final String value) {
        return VALUE_INDEX.require(value, "amazon s3 access keys config authentication type");
    }
}
