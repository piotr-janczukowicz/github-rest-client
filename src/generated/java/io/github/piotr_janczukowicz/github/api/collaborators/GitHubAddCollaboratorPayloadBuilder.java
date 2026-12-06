package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCollaboratorPayloadBuilder {

    private String permission;

    private GitHubAddCollaboratorPayloadBuilder() {}

    public static GitHubAddCollaboratorPayloadBuilder builder() {
        return new GitHubAddCollaboratorPayloadBuilder();
    }

    public static GitHubAddCollaboratorPayloadBuilder builder(final GitHubAddCollaboratorPayload from) {
        return new GitHubAddCollaboratorPayloadBuilder()
                .permission(from.permission());
    }

    public GitHubAddCollaboratorPayloadBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubAddCollaboratorPayload build() {
        return new GitHubAddCollaboratorPayload(permission);
    }
}
