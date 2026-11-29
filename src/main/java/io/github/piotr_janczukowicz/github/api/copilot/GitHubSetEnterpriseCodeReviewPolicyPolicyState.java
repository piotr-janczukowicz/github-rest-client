package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubSetEnterpriseCodeReviewPolicyPolicyState {
    ENABLED_FOR_ALL_ORGANIZATIONS("enabled_for_all_organizations"),
    DISABLED_FOR_ALL_ORGANIZATIONS("disabled_for_all_organizations"),
    CONFIGURED_BY_ORGANIZATION_ADMINS("configured_by_organization_admins");

    private static final EnumUtils.ValueIndex<GitHubSetEnterpriseCodeReviewPolicyPolicyState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSetEnterpriseCodeReviewPolicyPolicyState.class,
                    GitHubSetEnterpriseCodeReviewPolicyPolicyState::value);

    private final String value;

    GitHubSetEnterpriseCodeReviewPolicyPolicyState(final String value) {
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
    public static GitHubSetEnterpriseCodeReviewPolicyPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "set enterprise code review policy policy state");
    }
}
