package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApiOverviewArtifactAttestationsBuilder {

    private String trustDomain;
    private List<String> services;

    private GitHubApiOverviewArtifactAttestationsBuilder() {}

    public static GitHubApiOverviewArtifactAttestationsBuilder builder() {
        return new GitHubApiOverviewArtifactAttestationsBuilder();
    }

    public static GitHubApiOverviewArtifactAttestationsBuilder builder(final GitHubApiOverviewArtifactAttestations from) {
        return new GitHubApiOverviewArtifactAttestationsBuilder()
                .trustDomain(from.trustDomain())
                .services(from.services());
    }

    public GitHubApiOverviewArtifactAttestationsBuilder trustDomain(final String trustDomain) {
        this.trustDomain = trustDomain;
        return this;
    }

    public GitHubApiOverviewArtifactAttestationsBuilder services(final List<String> services) {
        this.services = services;
        return this;
    }

    public GitHubApiOverviewArtifactAttestations build() {
        return new GitHubApiOverviewArtifactAttestations(trustDomain, services);
    }
}
