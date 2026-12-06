package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder {

    private List<String> organizations;
    private List<GitHubCodingAgentCustomProperty> customProperties;

    private GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder() {}

    public static GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder builder() {
        return new GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder builder(final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload from) {
        return new GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder()
                .organizations(from.organizations())
                .customProperties(from.customProperties());
    }

    public GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder customProperties(final List<GitHubCodingAgentCustomProperty> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload build() {
        return new GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload(organizations, customProperties);
    }
}
