package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder {

    private List<String> organizations;
    private List<GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty> customProperties;

    private GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder() {}

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder() {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder();
    }

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder(final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload from) {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder()
                .organizations(from.organizations())
                .customProperties(from.customProperties());
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder customProperties(final List<GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload build() {
        return new GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload(organizations, customProperties);
    }
}
