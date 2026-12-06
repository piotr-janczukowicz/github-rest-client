package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePagesSitePayloadBuilder {

    private GitHubPagesBuildType buildType;
    private GitHubCreatePagesSiteSource source;

    private GitHubCreatePagesSitePayloadBuilder() {}

    public static GitHubCreatePagesSitePayloadBuilder builder() {
        return new GitHubCreatePagesSitePayloadBuilder();
    }

    public static GitHubCreatePagesSitePayloadBuilder builder(final GitHubCreatePagesSitePayload from) {
        return new GitHubCreatePagesSitePayloadBuilder()
                .buildType(from.buildType())
                .source(from.source());
    }

    public GitHubCreatePagesSitePayloadBuilder buildType(final GitHubPagesBuildType buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitHubCreatePagesSitePayloadBuilder source(final GitHubCreatePagesSiteSource source) {
        this.source = source;
        return this;
    }

    public GitHubCreatePagesSitePayload build() {
        return new GitHubCreatePagesSitePayload(buildType, source);
    }
}
