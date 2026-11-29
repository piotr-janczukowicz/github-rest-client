package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement {
    ENABLED("enabled"),
    DISABLED("disabled"),
    TESTING("testing");

    private static final EnumUtils.ValueIndex<GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement.class,
                    GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement::value);

    private final String value;

    GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement(final String value) {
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
    public static GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement of(final String value) {
        return VALUE_INDEX.require(value, "update pre receive hook enforcement for repo enforcement");
    }
}
