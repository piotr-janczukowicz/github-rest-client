package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder {

    private String propertyName;
    private List<String> values;

    private GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder() {}

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder() {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder(final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty from) {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .values(from.values());
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder values(final List<String> values) {
        this.values = values;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty build() {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty(propertyName, values);
    }
}
