package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCopilotSpaceForOrgPayloadBuilder {

    private String name;
    private String description;
    private String generalInstructions;
    private GitHubCopilotSpaceBaseRole baseRole;
    private List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes;

    private GitHubUpdateCopilotSpaceForOrgPayloadBuilder() {}

    public static GitHubUpdateCopilotSpaceForOrgPayloadBuilder builder() {
        return new GitHubUpdateCopilotSpaceForOrgPayloadBuilder();
    }

    public static GitHubUpdateCopilotSpaceForOrgPayloadBuilder builder(final GitHubUpdateCopilotSpaceForOrgPayload from) {
        return new GitHubUpdateCopilotSpaceForOrgPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .generalInstructions(from.generalInstructions())
                .baseRole(from.baseRole())
                .resourcesAttributes(from.resourcesAttributes());
    }

    public GitHubUpdateCopilotSpaceForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCopilotSpaceForOrgPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCopilotSpaceForOrgPayloadBuilder generalInstructions(final String generalInstructions) {
        this.generalInstructions = generalInstructions;
        return this;
    }

    public GitHubUpdateCopilotSpaceForOrgPayloadBuilder baseRole(final GitHubCopilotSpaceBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubUpdateCopilotSpaceForOrgPayloadBuilder resourcesAttributes(final List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes) {
        this.resourcesAttributes = resourcesAttributes;
        return this;
    }

    public GitHubUpdateCopilotSpaceForOrgPayload build() {
        return new GitHubUpdateCopilotSpaceForOrgPayload(name, description, generalInstructions, baseRole, resourcesAttributes);
    }
}
