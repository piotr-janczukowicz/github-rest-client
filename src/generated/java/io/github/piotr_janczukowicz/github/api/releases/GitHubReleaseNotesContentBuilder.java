package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseNotesContentBuilder {

    private String name;
    private String body;

    private GitHubReleaseNotesContentBuilder() {}

    public static GitHubReleaseNotesContentBuilder builder() {
        return new GitHubReleaseNotesContentBuilder();
    }

    public static GitHubReleaseNotesContentBuilder builder(final GitHubReleaseNotesContent from) {
        return new GitHubReleaseNotesContentBuilder()
                .name(from.name())
                .body(from.body());
    }

    public GitHubReleaseNotesContentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReleaseNotesContentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubReleaseNotesContent build() {
        return new GitHubReleaseNotesContent(name, body);
    }
}
