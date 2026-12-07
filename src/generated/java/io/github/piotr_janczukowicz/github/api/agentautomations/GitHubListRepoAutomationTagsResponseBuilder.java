package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListRepoAutomationTagsResponseBuilder {

    private List<GitHubAutomationTag> tags;
    private int totalCount;

    private GitHubListRepoAutomationTagsResponseBuilder() {}

    public static GitHubListRepoAutomationTagsResponseBuilder builder() {
        return new GitHubListRepoAutomationTagsResponseBuilder();
    }

    public static GitHubListRepoAutomationTagsResponseBuilder builder(final GitHubListRepoAutomationTagsResponse from) {
        return new GitHubListRepoAutomationTagsResponseBuilder()
                .tags(from.tags())
                .totalCount(from.totalCount());
    }

    public GitHubListRepoAutomationTagsResponseBuilder tags(final List<GitHubAutomationTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubListRepoAutomationTagsResponseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListRepoAutomationTagsResponse build() {
        return new GitHubListRepoAutomationTagsResponse(tags, totalCount);
    }
}
