package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCollaboratorPayloadBuilder {

    private GitHubUpdateCollaboratorRole role;

    private GitHubUpdateCollaboratorPayloadBuilder() {}

    public static GitHubUpdateCollaboratorPayloadBuilder builder() {
        return new GitHubUpdateCollaboratorPayloadBuilder();
    }

    public static GitHubUpdateCollaboratorPayloadBuilder builder(final GitHubUpdateCollaboratorPayload from) {
        return new GitHubUpdateCollaboratorPayloadBuilder()
                .role(from.role());
    }

    public GitHubUpdateCollaboratorPayloadBuilder role(final GitHubUpdateCollaboratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubUpdateCollaboratorPayload build() {
        return new GitHubUpdateCollaboratorPayload(role);
    }
}
