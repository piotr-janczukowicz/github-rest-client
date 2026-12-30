package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestArtifactVersionActorBuilder {

    private String login;
    private long id;

    private GitHubPullRequestArtifactVersionActorBuilder() {}

    public static GitHubPullRequestArtifactVersionActorBuilder builder() {
        return new GitHubPullRequestArtifactVersionActorBuilder();
    }

    public static GitHubPullRequestArtifactVersionActorBuilder builder(final GitHubPullRequestArtifactVersionActor from) {
        return new GitHubPullRequestArtifactVersionActorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubPullRequestArtifactVersionActorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubPullRequestArtifactVersionActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestArtifactVersionActor build() {
        return new GitHubPullRequestArtifactVersionActor(login, id);
    }
}
