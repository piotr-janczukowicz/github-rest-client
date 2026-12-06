package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueArtifactUpdatedByActorBuilder {

    private String login;
    private long id;

    private GitHubIssueArtifactUpdatedByActorBuilder() {}

    public static GitHubIssueArtifactUpdatedByActorBuilder builder() {
        return new GitHubIssueArtifactUpdatedByActorBuilder();
    }

    public static GitHubIssueArtifactUpdatedByActorBuilder builder(final GitHubIssueArtifactUpdatedByActor from) {
        return new GitHubIssueArtifactUpdatedByActorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubIssueArtifactUpdatedByActorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubIssueArtifactUpdatedByActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueArtifactUpdatedByActor build() {
        return new GitHubIssueArtifactUpdatedByActor(login, id);
    }
}
