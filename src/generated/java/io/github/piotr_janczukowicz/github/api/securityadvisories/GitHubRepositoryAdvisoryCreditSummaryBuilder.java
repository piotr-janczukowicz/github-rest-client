package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryAdvisoryCreditSummaryBuilder {

    private String login;
    private GitHubSecurityAdvisoryCreditType type;

    private GitHubRepositoryAdvisoryCreditSummaryBuilder() {}

    public static GitHubRepositoryAdvisoryCreditSummaryBuilder builder() {
        return new GitHubRepositoryAdvisoryCreditSummaryBuilder();
    }

    public static GitHubRepositoryAdvisoryCreditSummaryBuilder builder(final GitHubRepositoryAdvisoryCreditSummary from) {
        return new GitHubRepositoryAdvisoryCreditSummaryBuilder()
                .login(from.login())
                .type(from.type());
    }

    public GitHubRepositoryAdvisoryCreditSummaryBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditSummaryBuilder type(final GitHubSecurityAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditSummary build() {
        return new GitHubRepositoryAdvisoryCreditSummary(login, type);
    }
}
