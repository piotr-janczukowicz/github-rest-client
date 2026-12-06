package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAttestationsFilterBuilder {

    private String predicateType;

    private GitHubListAttestationsFilterBuilder() {}

    public static GitHubListAttestationsFilterBuilder builder() {
        return new GitHubListAttestationsFilterBuilder();
    }

    public static GitHubListAttestationsFilterBuilder builder(final GitHubListAttestationsFilter from) {
        return new GitHubListAttestationsFilterBuilder()
                .predicateType(from.predicateType());
    }

    public GitHubListAttestationsFilterBuilder predicateType(final String predicateType) {
        this.predicateType = predicateType;
        return this;
    }

    public GitHubListAttestationsFilter build() {
        return new GitHubListAttestationsFilter(predicateType);
    }
}
