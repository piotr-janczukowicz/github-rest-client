package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueArtifactCreatorBuilder {

    private String login;
    private long id;

    private GitHubIssueArtifactCreatorBuilder() {}

    public static GitHubIssueArtifactCreatorBuilder builder() {
        return new GitHubIssueArtifactCreatorBuilder();
    }

    public static GitHubIssueArtifactCreatorBuilder builder(final GitHubIssueArtifactCreator from) {
        return new GitHubIssueArtifactCreatorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubIssueArtifactCreatorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubIssueArtifactCreatorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueArtifactCreator build() {
        return new GitHubIssueArtifactCreator(login, id);
    }
}
