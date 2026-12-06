package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder {

    private Long integrationId;

    private GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder() {}

    public static GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder builder() {
        return new GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder();
    }

    public static GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder builder(final GitHubRevokeDelegatedCredentialAuthorizationsFilter from) {
        return new GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder()
                .integrationId(from.integrationId());
    }

    public GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder integrationId(final Long integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubRevokeDelegatedCredentialAuthorizationsFilter build() {
        return new GitHubRevokeDelegatedCredentialAuthorizationsFilter(integrationId);
    }
}
