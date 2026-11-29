package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubEnterpriseCopilotCodeReviewPolicyPolicyState {
    ENABLED_FOR_ALL_ORGANIZATIONS("enabled_for_all_organizations"),
    DISABLED_FOR_ALL_ORGANIZATIONS("disabled_for_all_organizations"),
    CONFIGURED_BY_ORGANIZATION_ADMINS("configured_by_organization_admins"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseCopilotCodeReviewPolicyPolicyState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseCopilotCodeReviewPolicyPolicyState.class,
                    GitHubEnterpriseCopilotCodeReviewPolicyPolicyState::value);

    private final String value;

    GitHubEnterpriseCopilotCodeReviewPolicyPolicyState(final String value) {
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
    public static GitHubEnterpriseCopilotCodeReviewPolicyPolicyState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
