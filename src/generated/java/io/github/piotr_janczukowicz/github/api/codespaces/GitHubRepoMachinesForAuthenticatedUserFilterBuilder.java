package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepoMachinesForAuthenticatedUserFilterBuilder {

    private String location;
    private String clientIp;
    private String ref;

    private GitHubRepoMachinesForAuthenticatedUserFilterBuilder() {}

    public static GitHubRepoMachinesForAuthenticatedUserFilterBuilder builder() {
        return new GitHubRepoMachinesForAuthenticatedUserFilterBuilder();
    }

    public static GitHubRepoMachinesForAuthenticatedUserFilterBuilder builder(final GitHubRepoMachinesForAuthenticatedUserFilter from) {
        return new GitHubRepoMachinesForAuthenticatedUserFilterBuilder()
                .location(from.location())
                .clientIp(from.clientIp())
                .ref(from.ref());
    }

    public GitHubRepoMachinesForAuthenticatedUserFilterBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubRepoMachinesForAuthenticatedUserFilterBuilder clientIp(final String clientIp) {
        this.clientIp = clientIp;
        return this;
    }

    public GitHubRepoMachinesForAuthenticatedUserFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubRepoMachinesForAuthenticatedUserFilter build() {
        return new GitHubRepoMachinesForAuthenticatedUserFilter(location, clientIp, ref);
    }
}
