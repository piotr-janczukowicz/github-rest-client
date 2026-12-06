package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCollaboratorForUserPayloadBuilder {

    private GitHubCopilotSpaceActorType actorType;
    private String actorIdentifier;
    private GitHubCopilotSpaceCollaboratorRole role;

    private GitHubAddCollaboratorForUserPayloadBuilder() {}

    public static GitHubAddCollaboratorForUserPayloadBuilder builder() {
        return new GitHubAddCollaboratorForUserPayloadBuilder();
    }

    public static GitHubAddCollaboratorForUserPayloadBuilder builder(final GitHubAddCollaboratorForUserPayload from) {
        return new GitHubAddCollaboratorForUserPayloadBuilder()
                .actorType(from.actorType())
                .actorIdentifier(from.actorIdentifier())
                .role(from.role());
    }

    public GitHubAddCollaboratorForUserPayloadBuilder actorType(final GitHubCopilotSpaceActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubAddCollaboratorForUserPayloadBuilder actorIdentifier(final String actorIdentifier) {
        this.actorIdentifier = actorIdentifier;
        return this;
    }

    public GitHubAddCollaboratorForUserPayloadBuilder role(final GitHubCopilotSpaceCollaboratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubAddCollaboratorForUserPayload build() {
        return new GitHubAddCollaboratorForUserPayload(actorType, actorIdentifier, role);
    }
}
