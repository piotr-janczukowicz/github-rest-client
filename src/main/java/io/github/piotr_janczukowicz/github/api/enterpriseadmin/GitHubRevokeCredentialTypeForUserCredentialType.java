package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubRevokeCredentialTypeForUserCredentialType {
    CLASSIC_PAT("classic_pat"),
    FINE_GRAINED_PAT("fine_grained_pat"),
    SSH_KEY("ssh_key"),
    OAUTH_APP_TOKEN("oauth_app_token");

    private static final EnumUtils.ValueIndex<GitHubRevokeCredentialTypeForUserCredentialType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubRevokeCredentialTypeForUserCredentialType.class,
                    GitHubRevokeCredentialTypeForUserCredentialType::value);

    private final String value;

    GitHubRevokeCredentialTypeForUserCredentialType(final String value) {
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
    public static GitHubRevokeCredentialTypeForUserCredentialType of(final String value) {
        return VALUE_INDEX.require(value, "revoke credential type for user credential type");
    }
}
