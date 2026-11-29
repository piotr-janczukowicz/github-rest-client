package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    DELEGATE_TO_TEAMS_AND_APPS("delegate_to_teams_and_apps"),
    DELEGATE_TO_ORGANIZATIONS("delegate_to_organizations"),
    DELEGATE_TO_DEFAULT("delegate_to_default"),
    UNCONFIGURED("unconfigured"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<
                    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.class,
                    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState::value);

    private final String value;

    GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState(final String value) {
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
    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
