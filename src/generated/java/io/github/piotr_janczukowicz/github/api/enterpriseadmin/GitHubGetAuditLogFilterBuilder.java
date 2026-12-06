package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAuditLogFilterBuilder {

    private String phrase;
    private GitHubGetAuditLogInclude include;
    private GitHubGetAuditLogOrder order;

    private GitHubGetAuditLogFilterBuilder() {}

    public static GitHubGetAuditLogFilterBuilder builder() {
        return new GitHubGetAuditLogFilterBuilder();
    }

    public static GitHubGetAuditLogFilterBuilder builder(final GitHubGetAuditLogFilter from) {
        return new GitHubGetAuditLogFilterBuilder()
                .phrase(from.phrase())
                .include(from.include())
                .order(from.order());
    }

    public GitHubGetAuditLogFilterBuilder phrase(final String phrase) {
        this.phrase = phrase;
        return this;
    }

    public GitHubGetAuditLogFilterBuilder include(final GitHubGetAuditLogInclude include) {
        this.include = include;
        return this;
    }

    public GitHubGetAuditLogFilterBuilder order(final GitHubGetAuditLogOrder order) {
        this.order = order;
        return this;
    }

    public GitHubGetAuditLogFilter build() {
        return new GitHubGetAuditLogFilter(phrase, include, order);
    }
}
