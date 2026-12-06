package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConvertMemberToOutsideCollaboratorPayloadBuilder {

    private Boolean async;

    private GitHubConvertMemberToOutsideCollaboratorPayloadBuilder() {}

    public static GitHubConvertMemberToOutsideCollaboratorPayloadBuilder builder() {
        return new GitHubConvertMemberToOutsideCollaboratorPayloadBuilder();
    }

    public static GitHubConvertMemberToOutsideCollaboratorPayloadBuilder builder(final GitHubConvertMemberToOutsideCollaboratorPayload from) {
        return new GitHubConvertMemberToOutsideCollaboratorPayloadBuilder()
                .async(from.async());
    }

    public GitHubConvertMemberToOutsideCollaboratorPayloadBuilder async(final Boolean async) {
        this.async = async;
        return this;
    }

    public GitHubConvertMemberToOutsideCollaboratorPayload build() {
        return new GitHubConvertMemberToOutsideCollaboratorPayload(async);
    }
}
