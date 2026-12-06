package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder {

    private String login;
    private long id;

    private GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder() {}

    public static GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder builder() {
        return new GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder();
    }

    public static GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder builder(final GitHubGetIssueArtifactResponseWithVersionsVersionActor from) {
        return new GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder()
                .login(from.login())
                .id(from.id());
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionActor build() {
        return new GitHubGetIssueArtifactResponseWithVersionsVersionActor(login, id);
    }
}
