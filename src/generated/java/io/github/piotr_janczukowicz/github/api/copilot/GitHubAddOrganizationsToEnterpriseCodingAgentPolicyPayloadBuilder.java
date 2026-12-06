package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder {

    private List<String> organizations;
    private List<GitHubCodingAgentCustomProperty> customProperties;

    private GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder() {}

    public static GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder builder() {
        return new GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder();
    }

    public static GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder builder(final GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload from) {
        return new GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder()
                .organizations(from.organizations())
                .customProperties(from.customProperties());
    }

    public GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder customProperties(final List<GitHubCodingAgentCustomProperty> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload build() {
        return new GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload(organizations, customProperties);
    }
}
