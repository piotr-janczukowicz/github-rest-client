package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder builder(final GitHubGetTaskByRepoAndIdResponseArtifactDataById from) {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataById build() {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataById(id, globalId);
    }
}
