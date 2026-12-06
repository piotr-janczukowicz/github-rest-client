package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder {

    private long id;
    private GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType type;

    private GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder() {}

    public static GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder builder() {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder();
    }

    public static GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder builder(final GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer from) {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder type(final GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer build() {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer(id, type);
    }
}
