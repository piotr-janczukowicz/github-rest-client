package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder {

    private String path;
    private String ref;
    private long repositoryId;
    private String sha;

    private GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder() {}

    public static GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder builder() {
        return new GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder();
    }

    public static GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder builder(final GitHubRepositoryRuleParamsWorkflowFileReference from) {
        return new GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder()
                .path(from.path())
                .ref(from.ref())
                .repositoryId(from.repositoryId())
                .sha(from.sha());
    }

    public GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubRepositoryRuleParamsWorkflowFileReference build() {
        return new GitHubRepositoryRuleParamsWorkflowFileReference(path, ref, repositoryId, sha);
    }
}
