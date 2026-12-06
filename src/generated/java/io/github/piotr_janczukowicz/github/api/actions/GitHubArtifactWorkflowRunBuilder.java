package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubArtifactWorkflowRunBuilder {

    private Long id;
    private Long repositoryId;
    private Long headRepositoryId;
    private String headBranch;
    private String headSha;

    private GitHubArtifactWorkflowRunBuilder() {}

    public static GitHubArtifactWorkflowRunBuilder builder() {
        return new GitHubArtifactWorkflowRunBuilder();
    }

    public static GitHubArtifactWorkflowRunBuilder builder(final GitHubArtifactWorkflowRun from) {
        return new GitHubArtifactWorkflowRunBuilder()
                .id(from.id())
                .repositoryId(from.repositoryId())
                .headRepositoryId(from.headRepositoryId())
                .headBranch(from.headBranch())
                .headSha(from.headSha());
    }

    public GitHubArtifactWorkflowRunBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubArtifactWorkflowRunBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubArtifactWorkflowRunBuilder headRepositoryId(final Long headRepositoryId) {
        this.headRepositoryId = headRepositoryId;
        return this;
    }

    public GitHubArtifactWorkflowRunBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubArtifactWorkflowRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubArtifactWorkflowRun build() {
        return new GitHubArtifactWorkflowRun(id, repositoryId, headRepositoryId, headBranch, headSha);
    }
}
