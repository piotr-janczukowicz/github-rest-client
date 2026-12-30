package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestArtifactUpdatedByActorBuilder {

    private String login;
    private long id;

    private GitHubPullRequestArtifactUpdatedByActorBuilder() {}

    public static GitHubPullRequestArtifactUpdatedByActorBuilder builder() {
        return new GitHubPullRequestArtifactUpdatedByActorBuilder();
    }

    public static GitHubPullRequestArtifactUpdatedByActorBuilder builder(final GitHubPullRequestArtifactUpdatedByActor from) {
        return new GitHubPullRequestArtifactUpdatedByActorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubPullRequestArtifactUpdatedByActorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubPullRequestArtifactUpdatedByActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestArtifactUpdatedByActor build() {
        return new GitHubPullRequestArtifactUpdatedByActor(login, id);
    }
}
