package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCredentialAuthorizationCredentialType {
    PERSONAL_ACCESS_TOKEN("personal access token"),
    SSH_KEY("SSH key"),
    OAUTH_APP_TOKEN("OAuth app token"),
    GITHUB_APP_TOKEN("GitHub app token"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCredentialAuthorizationCredentialType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCredentialAuthorizationCredentialType.class,
                    GitHubCredentialAuthorizationCredentialType::value);

    private final String value;

    GitHubCredentialAuthorizationCredentialType(final String value) {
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
    public static GitHubCredentialAuthorizationCredentialType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
