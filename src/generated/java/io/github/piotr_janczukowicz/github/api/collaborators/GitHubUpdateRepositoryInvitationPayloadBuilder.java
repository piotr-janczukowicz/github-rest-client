package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryInvitationPayloadBuilder {

    private GitHubRepositoryInvitationPermission permissions;

    private GitHubUpdateRepositoryInvitationPayloadBuilder() {}

    public static GitHubUpdateRepositoryInvitationPayloadBuilder builder() {
        return new GitHubUpdateRepositoryInvitationPayloadBuilder();
    }

    public static GitHubUpdateRepositoryInvitationPayloadBuilder builder(final GitHubUpdateRepositoryInvitationPayload from) {
        return new GitHubUpdateRepositoryInvitationPayloadBuilder()
                .permissions(from.permissions());
    }

    public GitHubUpdateRepositoryInvitationPayloadBuilder permissions(final GitHubRepositoryInvitationPermission permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubUpdateRepositoryInvitationPayload build() {
        return new GitHubUpdateRepositoryInvitationPayload(permissions);
    }
}
