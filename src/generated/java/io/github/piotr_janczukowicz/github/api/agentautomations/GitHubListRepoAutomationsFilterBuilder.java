package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationsFilterBuilder {

    private GitHubAutomationListType type;
    private String tagId;
    private Boolean isTagMembershipIncluded;

    private GitHubListRepoAutomationsFilterBuilder() {}

    public static GitHubListRepoAutomationsFilterBuilder builder() {
        return new GitHubListRepoAutomationsFilterBuilder();
    }

    public static GitHubListRepoAutomationsFilterBuilder builder(final GitHubListRepoAutomationsFilter from) {
        return new GitHubListRepoAutomationsFilterBuilder()
                .type(from.type())
                .tagId(from.tagId())
                .isTagMembershipIncluded(from.isTagMembershipIncluded());
    }

    public GitHubListRepoAutomationsFilterBuilder type(final GitHubAutomationListType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepoAutomationsFilterBuilder tagId(final String tagId) {
        this.tagId = tagId;
        return this;
    }

    public GitHubListRepoAutomationsFilterBuilder isTagMembershipIncluded(final Boolean isTagMembershipIncluded) {
        this.isTagMembershipIncluded = isTagMembershipIncluded;
        return this;
    }

    public GitHubListRepoAutomationsFilter build() {
        return new GitHubListRepoAutomationsFilter(type, tagId, isTagMembershipIncluded);
    }
}
