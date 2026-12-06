package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateImportPayloadBuilder {

    private String vcsUsername;
    private String vcsPassword;
    private GitHubImportVcs vcs;
    private String tfvcProject;

    private GitHubUpdateImportPayloadBuilder() {}

    public static GitHubUpdateImportPayloadBuilder builder() {
        return new GitHubUpdateImportPayloadBuilder();
    }

    public static GitHubUpdateImportPayloadBuilder builder(final GitHubUpdateImportPayload from) {
        return new GitHubUpdateImportPayloadBuilder()
                .vcsUsername(from.vcsUsername())
                .vcsPassword(from.vcsPassword())
                .vcs(from.vcs())
                .tfvcProject(from.tfvcProject());
    }

    public GitHubUpdateImportPayloadBuilder vcsUsername(final String vcsUsername) {
        this.vcsUsername = vcsUsername;
        return this;
    }

    public GitHubUpdateImportPayloadBuilder vcsPassword(final String vcsPassword) {
        this.vcsPassword = vcsPassword;
        return this;
    }

    public GitHubUpdateImportPayloadBuilder vcs(final GitHubImportVcs vcs) {
        this.vcs = vcs;
        return this;
    }

    public GitHubUpdateImportPayloadBuilder tfvcProject(final String tfvcProject) {
        this.tfvcProject = tfvcProject;
        return this;
    }

    public GitHubUpdateImportPayload build() {
        return new GitHubUpdateImportPayload(vcsUsername, vcsPassword, vcs, tfvcProject);
    }
}
