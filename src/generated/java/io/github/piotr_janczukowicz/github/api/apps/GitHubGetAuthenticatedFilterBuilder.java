package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAuthenticatedFilterBuilder {

    private String clientId;

    private GitHubGetAuthenticatedFilterBuilder() {}

    public static GitHubGetAuthenticatedFilterBuilder builder() {
        return new GitHubGetAuthenticatedFilterBuilder();
    }

    public static GitHubGetAuthenticatedFilterBuilder builder(final GitHubGetAuthenticatedFilter from) {
        return new GitHubGetAuthenticatedFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubGetAuthenticatedFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubGetAuthenticatedFilter build() {
        return new GitHubGetAuthenticatedFilter(clientId);
    }
}
