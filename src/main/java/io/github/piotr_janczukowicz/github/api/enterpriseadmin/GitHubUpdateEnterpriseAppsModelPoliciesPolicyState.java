package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateEnterpriseAppsModelPoliciesPolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    OPTIONAL("optional");

    private static final EnumUtils.ValueIndex<GitHubUpdateEnterpriseAppsModelPoliciesPolicyState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpdateEnterpriseAppsModelPoliciesPolicyState.class,
                    GitHubUpdateEnterpriseAppsModelPoliciesPolicyState::value);

    private final String value;

    GitHubUpdateEnterpriseAppsModelPoliciesPolicyState(final String value) {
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
    public static GitHubUpdateEnterpriseAppsModelPoliciesPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "update enterprise apps model policies policy state");
    }
}
