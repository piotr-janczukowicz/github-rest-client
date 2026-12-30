package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder {

    private List<String> organizations;
    private List<GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty> customProperties;

    private GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder() {}

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder() {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder(final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload from) {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder()
                .organizations(from.organizations())
                .customProperties(from.customProperties());
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder customProperties(final List<GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload build() {
        return new GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload(organizations, customProperties);
    }
}
