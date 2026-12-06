package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCopilotSpaceForUserPayloadBuilder {

    private String name;
    private String description;
    private String generalInstructions;
    private GitHubCopilotSpaceUserBaseRole baseRole;
    private List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes;

    private GitHubUpdateCopilotSpaceForUserPayloadBuilder() {}

    public static GitHubUpdateCopilotSpaceForUserPayloadBuilder builder() {
        return new GitHubUpdateCopilotSpaceForUserPayloadBuilder();
    }

    public static GitHubUpdateCopilotSpaceForUserPayloadBuilder builder(final GitHubUpdateCopilotSpaceForUserPayload from) {
        return new GitHubUpdateCopilotSpaceForUserPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .generalInstructions(from.generalInstructions())
                .baseRole(from.baseRole())
                .resourcesAttributes(from.resourcesAttributes());
    }

    public GitHubUpdateCopilotSpaceForUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCopilotSpaceForUserPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCopilotSpaceForUserPayloadBuilder generalInstructions(final String generalInstructions) {
        this.generalInstructions = generalInstructions;
        return this;
    }

    public GitHubUpdateCopilotSpaceForUserPayloadBuilder baseRole(final GitHubCopilotSpaceUserBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubUpdateCopilotSpaceForUserPayloadBuilder resourcesAttributes(final List<GitHubCopilotSpaceResourceAttributeInput> resourcesAttributes) {
        this.resourcesAttributes = resourcesAttributes;
        return this;
    }

    public GitHubUpdateCopilotSpaceForUserPayload build() {
        return new GitHubUpdateCopilotSpaceForUserPayload(name, description, generalInstructions, baseRole, resourcesAttributes);
    }
}
