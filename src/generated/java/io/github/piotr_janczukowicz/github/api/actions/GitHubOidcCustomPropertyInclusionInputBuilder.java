package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOidcCustomPropertyInclusionInputBuilder {

    private String customPropertyName;

    private GitHubOidcCustomPropertyInclusionInputBuilder() {}

    public static GitHubOidcCustomPropertyInclusionInputBuilder builder() {
        return new GitHubOidcCustomPropertyInclusionInputBuilder();
    }

    public static GitHubOidcCustomPropertyInclusionInputBuilder builder(final GitHubOidcCustomPropertyInclusionInput from) {
        return new GitHubOidcCustomPropertyInclusionInputBuilder()
                .customPropertyName(from.customPropertyName());
    }

    public GitHubOidcCustomPropertyInclusionInputBuilder customPropertyName(final String customPropertyName) {
        this.customPropertyName = customPropertyName;
        return this;
    }

    public GitHubOidcCustomPropertyInclusionInput build() {
        return new GitHubOidcCustomPropertyInclusionInput(customPropertyName);
    }
}
