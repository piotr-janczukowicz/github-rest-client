package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoAutomationFilterBuilder {

    private Boolean isTagMembershipIncluded;

    private GitHubGetRepoAutomationFilterBuilder() {}

    public static GitHubGetRepoAutomationFilterBuilder builder() {
        return new GitHubGetRepoAutomationFilterBuilder();
    }

    public static GitHubGetRepoAutomationFilterBuilder builder(final GitHubGetRepoAutomationFilter from) {
        return new GitHubGetRepoAutomationFilterBuilder()
                .isTagMembershipIncluded(from.isTagMembershipIncluded());
    }

    public GitHubGetRepoAutomationFilterBuilder isTagMembershipIncluded(final Boolean isTagMembershipIncluded) {
        this.isTagMembershipIncluded = isTagMembershipIncluded;
        return this;
    }

    public GitHubGetRepoAutomationFilter build() {
        return new GitHubGetRepoAutomationFilter(isTagMembershipIncluded);
    }
}
