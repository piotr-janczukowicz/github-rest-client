package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubShortBlobBuilder {

    private String url;
    private String sha;

    private GitHubShortBlobBuilder() {}

    public static GitHubShortBlobBuilder builder() {
        return new GitHubShortBlobBuilder();
    }

    public static GitHubShortBlobBuilder builder(final GitHubShortBlob from) {
        return new GitHubShortBlobBuilder()
                .url(from.url())
                .sha(from.sha());
    }

    public GitHubShortBlobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubShortBlobBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubShortBlob build() {
        return new GitHubShortBlob(url, sha);
    }
}
