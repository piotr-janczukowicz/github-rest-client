package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder {

    private List<String> filePatterns;
    private int minimumApprovals;
    private GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer reviewer;

    private GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder() {}

    public static GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder builder() {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder();
    }

    public static GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder builder(final GitHubRepositoryRuleParamsRequiredReviewerConfiguration from) {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder()
                .filePatterns(from.filePatterns())
                .minimumApprovals(from.minimumApprovals())
                .reviewer(from.reviewer());
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder filePatterns(final List<String> filePatterns) {
        this.filePatterns = filePatterns;
        return this;
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder minimumApprovals(final int minimumApprovals) {
        this.minimumApprovals = minimumApprovals;
        return this;
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder reviewer(final GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubRepositoryRuleParamsRequiredReviewerConfiguration build() {
        return new GitHubRepositoryRuleParamsRequiredReviewerConfiguration(filePatterns, minimumApprovals, reviewer);
    }
}
