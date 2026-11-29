package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    DELEGATE_TO_ORGANIZATIONS("delegate_to_organizations");

    private static final EnumUtils.ValueIndex<GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState.class,
                    GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState::value);

    private final String value;

    GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState(final String value) {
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
    public static GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "update enterprise model policies payload default availability policy state");
    }
}
