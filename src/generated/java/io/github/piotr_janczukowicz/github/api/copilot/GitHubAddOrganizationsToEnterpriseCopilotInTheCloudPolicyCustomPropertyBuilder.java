package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder {

    private String propertyName;
    private List<String> values;

    private GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder() {}

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder() {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder();
    }

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder(final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty from) {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .values(from.values());
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder values(final List<String> values) {
        this.values = values;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty build() {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty(propertyName, values);
    }
}
