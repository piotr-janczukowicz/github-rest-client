package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    DELEGATE_TO_ORGANIZATIONS("delegate_to_organizations");

    private static final EnumUtils.ValueIndex<GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState.class,
                    GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState::value);

    private final String value;

    GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState(final String value) {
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
    public static GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "update enterprise feature policies default availability policy state");
    }
}
