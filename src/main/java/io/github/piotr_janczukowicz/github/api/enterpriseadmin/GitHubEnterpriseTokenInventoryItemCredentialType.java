package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
@Deprecated
public enum GitHubEnterpriseTokenInventoryItemCredentialType {
    CLASSIC_PAT("classic_pat"),
    OAUTH_APP_USER_TOKEN("oauth_app_user_token"),
    GITHUB_APP_USER_TOKEN("github_app_user_token"),
    FINE_GRAINED_PAT("fine_grained_pat"),
    SSH_KEY("ssh_key"),
    GITHUB_APP_INSTALLATION("github_app_installation"),
    FEDERATED_JTI("federated_jti"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseTokenInventoryItemCredentialType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseTokenInventoryItemCredentialType.class,
                    GitHubEnterpriseTokenInventoryItemCredentialType::value);

    private final String value;

    GitHubEnterpriseTokenInventoryItemCredentialType(final String value) {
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
    public static GitHubEnterpriseTokenInventoryItemCredentialType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
