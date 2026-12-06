package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodespaceExportDetailsBuilder {

    private String state;
    private Instant completedAt;
    private String branch;
    private String sha;
    private String id;
    private String exportUrl;
    private String htmlUrl;

    private GitHubCodespaceExportDetailsBuilder() {}

    public static GitHubCodespaceExportDetailsBuilder builder() {
        return new GitHubCodespaceExportDetailsBuilder();
    }

    public static GitHubCodespaceExportDetailsBuilder builder(final GitHubCodespaceExportDetails from) {
        return new GitHubCodespaceExportDetailsBuilder()
                .state(from.state())
                .completedAt(from.completedAt())
                .branch(from.branch())
                .sha(from.sha())
                .id(from.id())
                .exportUrl(from.exportUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubCodespaceExportDetailsBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder exportUrl(final String exportUrl) {
        this.exportUrl = exportUrl;
        return this;
    }

    public GitHubCodespaceExportDetailsBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodespaceExportDetails build() {
        return new GitHubCodespaceExportDetails(state, completedAt, branch, sha, id, exportUrl, htmlUrl);
    }
}
