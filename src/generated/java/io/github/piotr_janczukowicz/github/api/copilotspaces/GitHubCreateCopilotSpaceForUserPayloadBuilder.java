package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCopilotSpaceForUserPayloadBuilder {

    private String name;
    private String description;
    private String generalInstructions;
    private GitHubCopilotSpaceUserBaseRole baseRole;
    private List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes;

    private GitHubCreateCopilotSpaceForUserPayloadBuilder() {}

    public static GitHubCreateCopilotSpaceForUserPayloadBuilder builder() {
        return new GitHubCreateCopilotSpaceForUserPayloadBuilder();
    }

    public static GitHubCreateCopilotSpaceForUserPayloadBuilder builder(final GitHubCreateCopilotSpaceForUserPayload from) {
        return new GitHubCreateCopilotSpaceForUserPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .generalInstructions(from.generalInstructions())
                .baseRole(from.baseRole())
                .resourcesAttributes(from.resourcesAttributes());
    }

    public GitHubCreateCopilotSpaceForUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCopilotSpaceForUserPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCopilotSpaceForUserPayloadBuilder generalInstructions(final String generalInstructions) {
        this.generalInstructions = generalInstructions;
        return this;
    }

    public GitHubCreateCopilotSpaceForUserPayloadBuilder baseRole(final GitHubCopilotSpaceUserBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCreateCopilotSpaceForUserPayloadBuilder resourcesAttributes(final List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes) {
        this.resourcesAttributes = resourcesAttributes;
        return this;
    }

    public GitHubCreateCopilotSpaceForUserPayload build() {
        return new GitHubCreateCopilotSpaceForUserPayload(name, description, generalInstructions, baseRole, resourcesAttributes);
    }
}
