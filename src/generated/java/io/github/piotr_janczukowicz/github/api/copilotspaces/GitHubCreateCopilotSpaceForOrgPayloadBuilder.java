package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCopilotSpaceForOrgPayloadBuilder {

    private String name;
    private String description;
    private String generalInstructions;
    private GitHubCopilotSpaceBaseRole baseRole;
    private List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes;

    private GitHubCreateCopilotSpaceForOrgPayloadBuilder() {}

    public static GitHubCreateCopilotSpaceForOrgPayloadBuilder builder() {
        return new GitHubCreateCopilotSpaceForOrgPayloadBuilder();
    }

    public static GitHubCreateCopilotSpaceForOrgPayloadBuilder builder(final GitHubCreateCopilotSpaceForOrgPayload from) {
        return new GitHubCreateCopilotSpaceForOrgPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .generalInstructions(from.generalInstructions())
                .baseRole(from.baseRole())
                .resourcesAttributes(from.resourcesAttributes());
    }

    public GitHubCreateCopilotSpaceForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCopilotSpaceForOrgPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCopilotSpaceForOrgPayloadBuilder generalInstructions(final String generalInstructions) {
        this.generalInstructions = generalInstructions;
        return this;
    }

    public GitHubCreateCopilotSpaceForOrgPayloadBuilder baseRole(final GitHubCopilotSpaceBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCreateCopilotSpaceForOrgPayloadBuilder resourcesAttributes(final List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes) {
        this.resourcesAttributes = resourcesAttributes;
        return this;
    }

    public GitHubCreateCopilotSpaceForOrgPayload build() {
        return new GitHubCreateCopilotSpaceForOrgPayload(name, description, generalInstructions, baseRole, resourcesAttributes);
    }
}
