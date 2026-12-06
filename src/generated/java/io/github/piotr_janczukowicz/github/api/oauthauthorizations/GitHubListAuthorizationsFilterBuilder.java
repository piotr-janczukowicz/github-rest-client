package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAuthorizationsFilterBuilder {

    private String clientId;

    private GitHubListAuthorizationsFilterBuilder() {}

    public static GitHubListAuthorizationsFilterBuilder builder() {
        return new GitHubListAuthorizationsFilterBuilder();
    }

    public static GitHubListAuthorizationsFilterBuilder builder(final GitHubListAuthorizationsFilter from) {
        return new GitHubListAuthorizationsFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubListAuthorizationsFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubListAuthorizationsFilter build() {
        return new GitHubListAuthorizationsFilter(clientId);
    }
}
