package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    DELEGATE_TO_ORGANIZATIONS("delegate_to_organizations"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState>
            VALUE_INDEX = EnumUtils.index(
                    GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.class,
                    GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState::value);

    private final String value;

    GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState(final String value) {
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
    public static GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
