package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListRepoAutomationsResponseBuilder {

    private List<GitHubListRepoAutomationsAutomation> automations;
    private int totalCount;

    private GitHubListRepoAutomationsResponseBuilder() {}

    public static GitHubListRepoAutomationsResponseBuilder builder() {
        return new GitHubListRepoAutomationsResponseBuilder();
    }

    public static GitHubListRepoAutomationsResponseBuilder builder(final GitHubListRepoAutomationsResponse from) {
        return new GitHubListRepoAutomationsResponseBuilder()
                .automations(from.automations())
                .totalCount(from.totalCount());
    }

    public GitHubListRepoAutomationsResponseBuilder automations(final List<GitHubListRepoAutomationsAutomation> automations) {
        this.automations = automations;
        return this;
    }

    public GitHubListRepoAutomationsResponseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListRepoAutomationsResponse build() {
        return new GitHubListRepoAutomationsResponse(automations, totalCount);
    }
}
