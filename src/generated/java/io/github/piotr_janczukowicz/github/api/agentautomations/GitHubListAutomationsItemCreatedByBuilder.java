package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAutomationsItemCreatedByBuilder {

    private Long id;

    private GitHubListAutomationsItemCreatedByBuilder() {}

    public static GitHubListAutomationsItemCreatedByBuilder builder() {
        return new GitHubListAutomationsItemCreatedByBuilder();
    }

    public static GitHubListAutomationsItemCreatedByBuilder builder(final GitHubListAutomationsItemCreatedBy from) {
        return new GitHubListAutomationsItemCreatedByBuilder()
                .id(from.id());
    }

    public GitHubListAutomationsItemCreatedByBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListAutomationsItemCreatedBy build() {
        return new GitHubListAutomationsItemCreatedBy(id);
    }
}
