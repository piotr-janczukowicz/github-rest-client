package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRuleSuitePullRequestMetadataBuilder {

    private Long id;
    private Integer number;
    private GitHubRuleSuitePullRequestUser user;
    private List<GitHubRuleSuiteReview> reviews;
    private GitHubRuleSuiteProofOfPresence proofOfPresence;

    private GitHubRuleSuitePullRequestMetadataBuilder() {}

    public static GitHubRuleSuitePullRequestMetadataBuilder builder() {
        return new GitHubRuleSuitePullRequestMetadataBuilder();
    }

    public static GitHubRuleSuitePullRequestMetadataBuilder builder(final GitHubRuleSuitePullRequestMetadata from) {
        return new GitHubRuleSuitePullRequestMetadataBuilder()
                .id(from.id())
                .number(from.number())
                .user(from.user())
                .reviews(from.reviews())
                .proofOfPresence(from.proofOfPresence());
    }

    public GitHubRuleSuitePullRequestMetadataBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuitePullRequestMetadataBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubRuleSuitePullRequestMetadataBuilder user(final GitHubRuleSuitePullRequestUser user) {
        this.user = user;
        return this;
    }

    public GitHubRuleSuitePullRequestMetadataBuilder reviews(final List<GitHubRuleSuiteReview> reviews) {
        this.reviews = reviews;
        return this;
    }

    public GitHubRuleSuitePullRequestMetadataBuilder proofOfPresence(final GitHubRuleSuiteProofOfPresence proofOfPresence) {
        this.proofOfPresence = proofOfPresence;
        return this;
    }

    public GitHubRuleSuitePullRequestMetadata build() {
        return new GitHubRuleSuitePullRequestMetadata(id, number, user, reviews, proofOfPresence);
    }
}
