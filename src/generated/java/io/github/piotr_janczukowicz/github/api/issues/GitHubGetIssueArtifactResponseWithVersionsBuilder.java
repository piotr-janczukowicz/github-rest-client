package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetIssueArtifactResponseWithVersionsBuilder {

    private GitHubIssueArtifact artifact;
    private boolean hasNextPage;
    private int totalCount;
    private List<GitHubGetIssueArtifactResponseWithVersionsVersion> versions;

    private GitHubGetIssueArtifactResponseWithVersionsBuilder() {}

    public static GitHubGetIssueArtifactResponseWithVersionsBuilder builder() {
        return new GitHubGetIssueArtifactResponseWithVersionsBuilder();
    }

    public static GitHubGetIssueArtifactResponseWithVersionsBuilder builder(final GitHubGetIssueArtifactResponseWithVersions from) {
        return new GitHubGetIssueArtifactResponseWithVersionsBuilder()
                .artifact(from.artifact())
                .hasNextPage(from.hasNextPage())
                .totalCount(from.totalCount())
                .versions(from.versions());
    }

    public GitHubGetIssueArtifactResponseWithVersionsBuilder artifact(final GitHubIssueArtifact artifact) {
        this.artifact = artifact;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsBuilder hasNextPage(final boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsBuilder versions(final List<GitHubGetIssueArtifactResponseWithVersionsVersion> versions) {
        this.versions = versions;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersions build() {
        return new GitHubGetIssueArtifactResponseWithVersions(artifact, hasNextPage, totalCount, versions);
    }
}
