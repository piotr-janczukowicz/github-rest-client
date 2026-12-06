package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryAdvisoryCreditPayloadBuilder {

    private String login;
    private GitHubSecurityAdvisoryCreditType type;

    private GitHubRepositoryAdvisoryCreditPayloadBuilder() {}

    public static GitHubRepositoryAdvisoryCreditPayloadBuilder builder() {
        return new GitHubRepositoryAdvisoryCreditPayloadBuilder();
    }

    public static GitHubRepositoryAdvisoryCreditPayloadBuilder builder(final GitHubRepositoryAdvisoryCreditPayload from) {
        return new GitHubRepositoryAdvisoryCreditPayloadBuilder()
                .login(from.login())
                .type(from.type());
    }

    public GitHubRepositoryAdvisoryCreditPayloadBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditPayloadBuilder type(final GitHubSecurityAdvisoryCreditType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryAdvisoryCreditPayload build() {
        return new GitHubRepositoryAdvisoryCreditPayload(login, type);
    }
}
