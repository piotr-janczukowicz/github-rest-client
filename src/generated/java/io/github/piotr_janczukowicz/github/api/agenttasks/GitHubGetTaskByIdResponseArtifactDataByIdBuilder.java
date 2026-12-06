package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubGetTaskByIdResponseArtifactDataByIdBuilder() {}

    public static GitHubGetTaskByIdResponseArtifactDataByIdBuilder builder() {
        return new GitHubGetTaskByIdResponseArtifactDataByIdBuilder();
    }

    public static GitHubGetTaskByIdResponseArtifactDataByIdBuilder builder(final GitHubGetTaskByIdResponseArtifactDataById from) {
        return new GitHubGetTaskByIdResponseArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubGetTaskByIdResponseArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactDataById build() {
        return new GitHubGetTaskByIdResponseArtifactDataById(id, globalId);
    }
}
