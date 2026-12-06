package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSpdxSbomExternalRefBuilder {

    private String referenceCategory;
    private String referenceLocator;
    private String referenceType;

    private GitHubSpdxSbomExternalRefBuilder() {}

    public static GitHubSpdxSbomExternalRefBuilder builder() {
        return new GitHubSpdxSbomExternalRefBuilder();
    }

    public static GitHubSpdxSbomExternalRefBuilder builder(final GitHubSpdxSbomExternalRef from) {
        return new GitHubSpdxSbomExternalRefBuilder()
                .referenceCategory(from.referenceCategory())
                .referenceLocator(from.referenceLocator())
                .referenceType(from.referenceType());
    }

    public GitHubSpdxSbomExternalRefBuilder referenceCategory(final String referenceCategory) {
        this.referenceCategory = referenceCategory;
        return this;
    }

    public GitHubSpdxSbomExternalRefBuilder referenceLocator(final String referenceLocator) {
        this.referenceLocator = referenceLocator;
        return this;
    }

    public GitHubSpdxSbomExternalRefBuilder referenceType(final String referenceType) {
        this.referenceType = referenceType;
        return this;
    }

    public GitHubSpdxSbomExternalRef build() {
        return new GitHubSpdxSbomExternalRef(referenceCategory, referenceLocator, referenceType);
    }
}
