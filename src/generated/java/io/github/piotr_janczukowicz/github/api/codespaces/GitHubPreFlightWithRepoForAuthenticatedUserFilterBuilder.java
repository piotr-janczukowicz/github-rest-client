package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder {

    private String ref;
    private String clientIp;

    private GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder() {}

    public static GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder builder() {
        return new GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder();
    }

    public static GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder builder(final GitHubPreFlightWithRepoForAuthenticatedUserFilter from) {
        return new GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder()
                .ref(from.ref())
                .clientIp(from.clientIp());
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder clientIp(final String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    public GitHubPreFlightWithRepoForAuthenticatedUserFilter build() {
        return new GitHubPreFlightWithRepoForAuthenticatedUserFilter(ref, clientIp);
    }
}
