package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOidcCustomPropertyInclusionBuilder {

    private String customPropertyName;
    private GitHubOidcCustomPropertyInclusionSource inclusionSource;

    private GitHubOidcCustomPropertyInclusionBuilder() {}

    public static GitHubOidcCustomPropertyInclusionBuilder builder() {
        return new GitHubOidcCustomPropertyInclusionBuilder();
    }

    public static GitHubOidcCustomPropertyInclusionBuilder builder(final GitHubOidcCustomPropertyInclusion from) {
        return new GitHubOidcCustomPropertyInclusionBuilder()
                .customPropertyName(from.customPropertyName())
                .inclusionSource(from.inclusionSource());
    }

    public GitHubOidcCustomPropertyInclusionBuilder customPropertyName(final String customPropertyName) {
        this.customPropertyName = customPropertyName;
        return this;
    }

    public GitHubOidcCustomPropertyInclusionBuilder inclusionSource(final GitHubOidcCustomPropertyInclusionSource inclusionSource) {
        this.inclusionSource = inclusionSource;
        return this;
    }

    public GitHubOidcCustomPropertyInclusion build() {
        return new GitHubOidcCustomPropertyInclusion(customPropertyName, inclusionSource);
    }
}
