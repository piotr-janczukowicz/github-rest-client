package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@Generated
public final class GitHubRepositoryAdvisoryCreditBuilder {

    private GitHubSimpleUser user;
    private GitHubSecurityAdvisoryCreditType type;
    private GitHubRepositoryAdvisoryCreditState state;

    private GitHubRepositoryAdvisoryCreditBuilder() {}

    public static GitHubRepositoryAdvisoryCreditBuilder builder() {
        return new GitHubRepositoryAdvisoryCreditBuilder();
    }

    public static GitHubRepositoryAdvisoryCreditBuilder builder(final GitHubRepositoryAdvisoryCredit from) {
        return new GitHubRepositoryAdvisoryCreditBuilder()
                .user(from.user())
                .type(from.type())
                .state(from.state());
    }

    public GitHubRepositoryAdvisoryCreditBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditBuilder type(final GitHubSecurityAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditBuilder state(final GitHubRepositoryAdvisoryCreditState state) {
        this.state = state;
        return this;
    }

    public GitHubRepositoryAdvisoryCredit build() {
        return new GitHubRepositoryAdvisoryCredit(user, type, state);
    }
}
