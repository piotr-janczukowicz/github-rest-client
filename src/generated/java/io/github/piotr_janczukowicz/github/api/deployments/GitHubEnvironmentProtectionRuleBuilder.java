package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnvironmentProtectionRuleBuilder {

    private long id;
    private String nodeId;
    private String type;
    private Integer waitTimer;
    private Boolean preventSelfReview;
    private List<GitHubEnvironmentReviewerEntry> reviewers;

    private GitHubEnvironmentProtectionRuleBuilder() {}

    public static GitHubEnvironmentProtectionRuleBuilder builder() {
        return new GitHubEnvironmentProtectionRuleBuilder();
    }

    public static GitHubEnvironmentProtectionRuleBuilder builder(final GitHubEnvironmentProtectionRule from) {
        return new GitHubEnvironmentProtectionRuleBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .type(from.type())
                .waitTimer(from.waitTimer())
                .preventSelfReview(from.preventSelfReview())
                .reviewers(from.reviewers());
    }

    public GitHubEnvironmentProtectionRuleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnvironmentProtectionRuleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubEnvironmentProtectionRuleBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubEnvironmentProtectionRuleBuilder waitTimer(final Integer waitTimer) {
        this.waitTimer = waitTimer;
        return this;
    }

    public GitHubEnvironmentProtectionRuleBuilder preventSelfReview(final Boolean preventSelfReview) {
        this.preventSelfReview = preventSelfReview;
        return this;
    }

    public GitHubEnvironmentProtectionRuleBuilder reviewers(final List<GitHubEnvironmentReviewerEntry> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubEnvironmentProtectionRule build() {
        return new GitHubEnvironmentProtectionRule(id, nodeId, type, waitTimer, preventSelfReview, reviewers);
    }
}
