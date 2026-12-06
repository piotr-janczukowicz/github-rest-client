package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;

@Generated
public final class GitHubBranchWithProtectionBuilder {

    private String name;
    private GitHubCommit commit;
    private GitHubBranchWithProtectionLinks links;
    private boolean isProtected;
    private GitHubBranchProtection protection;
    private String protectionUrl;
    private String pattern;
    private Integer requiredApprovingReviewCount;

    private GitHubBranchWithProtectionBuilder() {}

    public static GitHubBranchWithProtectionBuilder builder() {
        return new GitHubBranchWithProtectionBuilder();
    }

    public static GitHubBranchWithProtectionBuilder builder(final GitHubBranchWithProtection from) {
        return new GitHubBranchWithProtectionBuilder()
                .name(from.name())
                .commit(from.commit())
                .links(from.links())
                .isProtected(from.isProtected())
                .protection(from.protection())
                .protectionUrl(from.protectionUrl())
                .pattern(from.pattern())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount());
    }

    public GitHubBranchWithProtectionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBranchWithProtectionBuilder commit(final GitHubCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubBranchWithProtectionBuilder links(final GitHubBranchWithProtectionLinks links) {
        this.links = links;
        return this;
    }

    public GitHubBranchWithProtectionBuilder isProtected(final boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubBranchWithProtectionBuilder protection(final GitHubBranchProtection protection) {
        this.protection = protection;
        return this;
    }

    public GitHubBranchWithProtectionBuilder protectionUrl(final String protectionUrl) {
        this.protectionUrl = protectionUrl;
        return this;
    }

    public GitHubBranchWithProtectionBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubBranchWithProtectionBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubBranchWithProtection build() {
        return new GitHubBranchWithProtection(name, commit, links, isProtected, protection, protectionUrl, pattern, requiredApprovingReviewCount);
    }
}
