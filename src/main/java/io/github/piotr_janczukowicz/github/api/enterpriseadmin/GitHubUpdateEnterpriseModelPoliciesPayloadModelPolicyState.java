package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    DELEGATE_TO_TEAMS_AND_APPS("delegate_to_teams_and_apps"),
    DELEGATE_TO_ORGANIZATIONS("delegate_to_organizations");

    private static final EnumUtils.ValueIndex<GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState.class,
                    GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState::value);

    private final String value;

    GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState(final String value) {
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
    public static GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "update enterprise model policies payload model policy state");
    }
}
