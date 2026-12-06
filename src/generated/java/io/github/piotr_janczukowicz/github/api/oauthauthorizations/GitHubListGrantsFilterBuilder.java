package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListGrantsFilterBuilder {

    private String clientId;

    private GitHubListGrantsFilterBuilder() {}

    public static GitHubListGrantsFilterBuilder builder() {
        return new GitHubListGrantsFilterBuilder();
    }

    public static GitHubListGrantsFilterBuilder builder(final GitHubListGrantsFilter from) {
        return new GitHubListGrantsFilterBuilder()
                .clientId(from.clientId());
    }

    public GitHubListGrantsFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubListGrantsFilter build() {
        return new GitHubListGrantsFilter(clientId);
    }
}
