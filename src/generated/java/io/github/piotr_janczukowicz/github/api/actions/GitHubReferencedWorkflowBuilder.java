package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReferencedWorkflowBuilder {

    private String path;
    private String sha;
    private String ref;

    private GitHubReferencedWorkflowBuilder() {}

    public static GitHubReferencedWorkflowBuilder builder() {
        return new GitHubReferencedWorkflowBuilder();
    }

    public static GitHubReferencedWorkflowBuilder builder(final GitHubReferencedWorkflow from) {
        return new GitHubReferencedWorkflowBuilder()
                .path(from.path())
                .sha(from.sha())
                .ref(from.ref());
    }

    public GitHubReferencedWorkflowBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubReferencedWorkflowBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubReferencedWorkflowBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubReferencedWorkflow build() {
        return new GitHubReferencedWorkflow(path, sha, ref);
    }
}
