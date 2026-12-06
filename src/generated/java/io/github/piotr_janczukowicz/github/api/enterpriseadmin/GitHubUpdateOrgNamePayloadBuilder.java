package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrgNamePayloadBuilder {

    private String login;

    private GitHubUpdateOrgNamePayloadBuilder() {}

    public static GitHubUpdateOrgNamePayloadBuilder builder() {
        return new GitHubUpdateOrgNamePayloadBuilder();
    }

    public static GitHubUpdateOrgNamePayloadBuilder builder(final GitHubUpdateOrgNamePayload from) {
        return new GitHubUpdateOrgNamePayloadBuilder()
                .login(from.login());
    }

    public GitHubUpdateOrgNamePayloadBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUpdateOrgNamePayload build() {
        return new GitHubUpdateOrgNamePayload(login);
    }
}
