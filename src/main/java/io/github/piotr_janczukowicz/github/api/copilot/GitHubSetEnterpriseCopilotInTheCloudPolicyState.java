package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubSetEnterpriseCopilotInTheCloudPolicyState {
    ENABLED_FOR_ALL_ORGS("enabled_for_all_orgs"),
    DISABLED_FOR_ALL_ORGS("disabled_for_all_orgs"),
    CONFIGURED_BY_ORG_ADMINS("configured_by_org_admins"),
    ENABLED_FOR_SELECTED_ORGS("enabled_for_selected_orgs");

    private static final EnumUtils.ValueIndex<GitHubSetEnterpriseCopilotInTheCloudPolicyState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSetEnterpriseCopilotInTheCloudPolicyState.class,
                    GitHubSetEnterpriseCopilotInTheCloudPolicyState::value);

    private final String value;

    GitHubSetEnterpriseCopilotInTheCloudPolicyState(final String value) {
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
    public static GitHubSetEnterpriseCopilotInTheCloudPolicyState of(final String value) {
        return VALUE_INDEX.require(value, "set enterprise copilot in the cloud policy state");
    }
}
