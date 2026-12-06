package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListWorkflowRunArtifactsFilterBuilder {

    private String name;
    private GitHubDirection direction;

    private GitHubListWorkflowRunArtifactsFilterBuilder() {}

    public static GitHubListWorkflowRunArtifactsFilterBuilder builder() {
        return new GitHubListWorkflowRunArtifactsFilterBuilder();
    }

    public static GitHubListWorkflowRunArtifactsFilterBuilder builder(final GitHubListWorkflowRunArtifactsFilter from) {
        return new GitHubListWorkflowRunArtifactsFilterBuilder()
                .name(from.name())
                .direction(from.direction());
    }

    public GitHubListWorkflowRunArtifactsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListWorkflowRunArtifactsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListWorkflowRunArtifactsFilter build() {
        return new GitHubListWorkflowRunArtifactsFilter(name, direction);
    }
}
