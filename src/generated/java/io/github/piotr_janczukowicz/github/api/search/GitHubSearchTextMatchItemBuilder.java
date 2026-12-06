package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSearchTextMatchItemBuilder {

    private String objectUrl;
    private String objectType;
    private String property;
    private String fragment;
    private List<GitHubSearchTextMatch> matches;

    private GitHubSearchTextMatchItemBuilder() {}

    public static GitHubSearchTextMatchItemBuilder builder() {
        return new GitHubSearchTextMatchItemBuilder();
    }

    public static GitHubSearchTextMatchItemBuilder builder(final GitHubSearchTextMatchItem from) {
        return new GitHubSearchTextMatchItemBuilder()
                .objectUrl(from.objectUrl())
                .objectType(from.objectType())
                .property(from.property())
                .fragment(from.fragment())
                .matches(from.matches());
    }

    public GitHubSearchTextMatchItemBuilder objectUrl(final String objectUrl) {
        this.objectUrl = objectUrl;
        return this;
    }

    public GitHubSearchTextMatchItemBuilder objectType(final String objectType) {
        this.objectType = objectType;
        return this;
    }

    public GitHubSearchTextMatchItemBuilder property(final String property) {
        this.property = property;
        return this;
    }

    public GitHubSearchTextMatchItemBuilder fragment(final String fragment) {
        this.fragment = fragment;
        return this;
    }

    public GitHubSearchTextMatchItemBuilder matches(final List<GitHubSearchTextMatch> matches) {
        this.matches = matches;
        return this;
    }

    public GitHubSearchTextMatchItem build() {
        return new GitHubSearchTextMatchItem(objectUrl, objectType, property, fragment, matches);
    }
}
