package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationsFilterBuilder {

    private GitHubAutomationListType type;

    private GitHubListAutomationsFilterBuilder() {}

    public static GitHubListAutomationsFilterBuilder builder() {
        return new GitHubListAutomationsFilterBuilder();
    }

    public static GitHubListAutomationsFilterBuilder builder(final GitHubListAutomationsFilter from) {
        return new GitHubListAutomationsFilterBuilder()
                .type(from.type());
    }

    public GitHubListAutomationsFilterBuilder type(final GitHubAutomationListType type) {
        this.type = type;
        return this;
    }

    public GitHubListAutomationsFilter build() {
        return new GitHubListAutomationsFilter(type);
    }
}
