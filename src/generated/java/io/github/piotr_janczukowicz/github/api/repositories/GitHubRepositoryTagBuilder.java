package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryTagBuilder {

    private String name;
    private GitHubRepositoryTagCommit commit;
    private String zipballUrl;
    private String tarballUrl;
    private String nodeId;

    private GitHubRepositoryTagBuilder() {}

    public static GitHubRepositoryTagBuilder builder() {
        return new GitHubRepositoryTagBuilder();
    }

    public static GitHubRepositoryTagBuilder builder(final GitHubRepositoryTag from) {
        return new GitHubRepositoryTagBuilder()
                .name(from.name())
                .commit(from.commit())
                .zipballUrl(from.zipballUrl())
                .tarballUrl(from.tarballUrl())
                .nodeId(from.nodeId());
    }

    public GitHubRepositoryTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryTagBuilder commit(final GitHubRepositoryTagCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubRepositoryTagBuilder zipballUrl(final String zipballUrl) {
        this.zipballUrl = zipballUrl;
        return this;
    }

    public GitHubRepositoryTagBuilder tarballUrl(final String tarballUrl) {
        this.tarballUrl = tarballUrl;
        return this;
    }

    public GitHubRepositoryTagBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepositoryTag build() {
        return new GitHubRepositoryTag(name, commit, zipballUrl, tarballUrl, nodeId);
    }
}
