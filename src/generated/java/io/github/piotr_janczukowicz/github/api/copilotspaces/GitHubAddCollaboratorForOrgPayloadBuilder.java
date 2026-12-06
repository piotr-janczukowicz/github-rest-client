package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCollaboratorForOrgPayloadBuilder {

    private GitHubCopilotSpaceActorType actorType;
    private String actorIdentifier;
    private GitHubCopilotSpaceCollaboratorRole role;

    private GitHubAddCollaboratorForOrgPayloadBuilder() {}

    public static GitHubAddCollaboratorForOrgPayloadBuilder builder() {
        return new GitHubAddCollaboratorForOrgPayloadBuilder();
    }

    public static GitHubAddCollaboratorForOrgPayloadBuilder builder(final GitHubAddCollaboratorForOrgPayload from) {
        return new GitHubAddCollaboratorForOrgPayloadBuilder()
                .actorType(from.actorType())
                .actorIdentifier(from.actorIdentifier())
                .role(from.role());
    }

    public GitHubAddCollaboratorForOrgPayloadBuilder actorType(final GitHubCopilotSpaceActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubAddCollaboratorForOrgPayloadBuilder actorIdentifier(final String actorIdentifier) {
        this.actorIdentifier = actorIdentifier;
        return this;
    }

    public GitHubAddCollaboratorForOrgPayloadBuilder role(final GitHubCopilotSpaceCollaboratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubAddCollaboratorForOrgPayload build() {
        return new GitHubAddCollaboratorForOrgPayload(actorType, actorIdentifier, role);
    }
}
