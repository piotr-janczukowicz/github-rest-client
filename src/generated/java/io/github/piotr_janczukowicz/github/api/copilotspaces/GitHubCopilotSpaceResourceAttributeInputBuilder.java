package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotSpaceResourceAttributeInputBuilder {

    private GitHubCopilotSpaceResourceType resourceType;
    private GitHubCopilotSpaceResourceAttributeInputMetadata metadata;

    private GitHubCopilotSpaceResourceAttributeInputBuilder() {}

    public static GitHubCopilotSpaceResourceAttributeInputBuilder builder() {
        return new GitHubCopilotSpaceResourceAttributeInputBuilder();
    }

    public static GitHubCopilotSpaceResourceAttributeInputBuilder builder(final GitHubCopilotSpaceResourceAttributeInput from) {
        return new GitHubCopilotSpaceResourceAttributeInputBuilder()
                .resourceType(from.resourceType())
                .metadata(from.metadata());
    }

    public GitHubCopilotSpaceResourceAttributeInputBuilder resourceType(final GitHubCopilotSpaceResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputBuilder metadata(final GitHubCopilotSpaceResourceAttributeInputMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInput build() {
        return new GitHubCopilotSpaceResourceAttributeInput(resourceType, metadata);
    }
}
