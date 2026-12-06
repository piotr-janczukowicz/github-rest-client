package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeOfConductBuilder {

    private String key;
    private String name;
    private String url;
    private String body;
    private String htmlUrl;

    private GitHubCodeOfConductBuilder() {}

    public static GitHubCodeOfConductBuilder builder() {
        return new GitHubCodeOfConductBuilder();
    }

    public static GitHubCodeOfConductBuilder builder(final GitHubCodeOfConduct from) {
        return new GitHubCodeOfConductBuilder()
                .key(from.key())
                .name(from.name())
                .url(from.url())
                .body(from.body())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubCodeOfConductBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCodeOfConductBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeOfConductBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeOfConductBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCodeOfConductBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeOfConduct build() {
        return new GitHubCodeOfConduct(key, name, url, body, htmlUrl);
    }
}
