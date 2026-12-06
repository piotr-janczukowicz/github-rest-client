package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsReviewerBuilder {

    private long id;
    private GitHubRepositoryRuleParamsReviewerType type;

    private GitHubRepositoryRuleParamsReviewerBuilder() {}

    public static GitHubRepositoryRuleParamsReviewerBuilder builder() {
        return new GitHubRepositoryRuleParamsReviewerBuilder();
    }

    public static GitHubRepositoryRuleParamsReviewerBuilder builder(final GitHubRepositoryRuleParamsReviewer from) {
        return new GitHubRepositoryRuleParamsReviewerBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubRepositoryRuleParamsReviewerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryRuleParamsReviewerBuilder type(final GitHubRepositoryRuleParamsReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleParamsReviewer build() {
        return new GitHubRepositoryRuleParamsReviewer(id, type);
    }
}
