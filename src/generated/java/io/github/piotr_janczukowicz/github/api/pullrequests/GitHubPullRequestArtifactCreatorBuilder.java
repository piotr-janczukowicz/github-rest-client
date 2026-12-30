package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestArtifactCreatorBuilder {

    private String login;
    private long id;

    private GitHubPullRequestArtifactCreatorBuilder() {}

    public static GitHubPullRequestArtifactCreatorBuilder builder() {
        return new GitHubPullRequestArtifactCreatorBuilder();
    }

    public static GitHubPullRequestArtifactCreatorBuilder builder(final GitHubPullRequestArtifactCreator from) {
        return new GitHubPullRequestArtifactCreatorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubPullRequestArtifactCreatorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubPullRequestArtifactCreatorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestArtifactCreator build() {
        return new GitHubPullRequestArtifactCreator(login, id);
    }
}
