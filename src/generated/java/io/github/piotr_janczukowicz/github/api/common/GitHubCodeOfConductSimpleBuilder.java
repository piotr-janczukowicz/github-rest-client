package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeOfConductSimpleBuilder {

    private String url;
    private String key;
    private String name;
    private String htmlUrl;

    private GitHubCodeOfConductSimpleBuilder() {}

    public static GitHubCodeOfConductSimpleBuilder builder() {
        return new GitHubCodeOfConductSimpleBuilder();
    }

    public static GitHubCodeOfConductSimpleBuilder builder(final GitHubCodeOfConductSimple from) {
        return new GitHubCodeOfConductSimpleBuilder()
                .url(from.url())
                .key(from.key())
                .name(from.name())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubCodeOfConductSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeOfConductSimpleBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCodeOfConductSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeOfConductSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeOfConductSimple build() {
        return new GitHubCodeOfConductSimple(url, key, name, htmlUrl);
    }
}
