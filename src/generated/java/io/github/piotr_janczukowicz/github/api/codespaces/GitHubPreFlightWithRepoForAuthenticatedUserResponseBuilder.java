package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@Generated
public final class GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder {

    private GitHubSimpleUser billableOwner;
    private GitHubCodespaceDefaults defaults;

    private GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder() {}

    public static GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder builder() {
        return new GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder();
    }

    public static GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder builder(final GitHubPreFlightWithRepoForAuthenticatedUserResponse from) {
        return new GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder()
                .billableOwner(from.billableOwner())
                .defaults(from.defaults());
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder billableOwner(final GitHubSimpleUser billableOwner) {
        this.billableOwner = billableOwner;
        return this;
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder defaults(final GitHubCodespaceDefaults defaults) {
        this.defaults = defaults;
        return this;
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserResponse build() {
        return new GitHubPreFlightWithRepoForAuthenticatedUserResponse(billableOwner, defaults);
    }
}
