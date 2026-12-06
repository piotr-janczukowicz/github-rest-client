package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder {

    private List<String> include;
    private List<String> exclude;

    private GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder() {}

    public static GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder builder() {
        return new GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder();
    }

    public static GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder builder(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath from) {
        return new GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubActionsPolicyWorkflowPathConditionWorkflowPath build() {
        return new GitHubActionsPolicyWorkflowPathConditionWorkflowPath(include, exclude);
    }
}
