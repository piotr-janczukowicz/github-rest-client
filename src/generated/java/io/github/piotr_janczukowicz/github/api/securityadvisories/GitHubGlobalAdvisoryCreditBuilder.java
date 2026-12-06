package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@Generated
public final class GitHubGlobalAdvisoryCreditBuilder {

    private GitHubSimpleUser user;
    private GitHubSecurityAdvisoryCreditType type;

    private GitHubGlobalAdvisoryCreditBuilder() {}

    public static GitHubGlobalAdvisoryCreditBuilder builder() {
        return new GitHubGlobalAdvisoryCreditBuilder();
    }

    public static GitHubGlobalAdvisoryCreditBuilder builder(final GitHubGlobalAdvisoryCredit from) {
        return new GitHubGlobalAdvisoryCreditBuilder()
                .user(from.user())
                .type(from.type());
    }

    public GitHubGlobalAdvisoryCreditBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubGlobalAdvisoryCreditBuilder type(final GitHubSecurityAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubGlobalAdvisoryCredit build() {
        return new GitHubGlobalAdvisoryCredit(user, type);
    }
}
