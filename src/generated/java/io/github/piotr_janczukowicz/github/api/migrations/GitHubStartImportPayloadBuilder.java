package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStartImportPayloadBuilder {

    private String vcsUrl;
    private GitHubImportVcs vcs;
    private String vcsUsername;
    private String vcsPassword;
    private String tfvcProject;

    private GitHubStartImportPayloadBuilder() {}

    public static GitHubStartImportPayloadBuilder builder() {
        return new GitHubStartImportPayloadBuilder();
    }

    public static GitHubStartImportPayloadBuilder builder(final GitHubStartImportPayload from) {
        return new GitHubStartImportPayloadBuilder()
                .vcsUrl(from.vcsUrl())
                .vcs(from.vcs())
                .vcsUsername(from.vcsUsername())
                .vcsPassword(from.vcsPassword())
                .tfvcProject(from.tfvcProject());
    }

    public GitHubStartImportPayloadBuilder vcsUrl(final String vcsUrl) {
        this.vcsUrl = vcsUrl;
        return this;
    }

    public GitHubStartImportPayloadBuilder vcs(final GitHubImportVcs vcs) {
        this.vcs = vcs;
        return this;
    }

    public GitHubStartImportPayloadBuilder vcsUsername(final String vcsUsername) {
        this.vcsUsername = vcsUsername;
        return this;
    }

    public GitHubStartImportPayloadBuilder vcsPassword(final String vcsPassword) {
        this.vcsPassword = vcsPassword;
        return this;
    }

    public GitHubStartImportPayloadBuilder tfvcProject(final String tfvcProject) {
        this.tfvcProject = tfvcProject;
        return this;
    }

    public GitHubStartImportPayload build() {
        return new GitHubStartImportPayload(vcsUrl, vcs, vcsUsername, vcsPassword, tfvcProject);
    }
}
