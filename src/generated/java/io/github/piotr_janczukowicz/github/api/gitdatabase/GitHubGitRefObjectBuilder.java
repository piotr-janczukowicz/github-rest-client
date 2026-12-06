package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitRefObjectBuilder {

    private String type;
    private String sha;
    private String url;

    private GitHubGitRefObjectBuilder() {}

    public static GitHubGitRefObjectBuilder builder() {
        return new GitHubGitRefObjectBuilder();
    }

    public static GitHubGitRefObjectBuilder builder(final GitHubGitRefObject from) {
        return new GitHubGitRefObjectBuilder()
                .type(from.type())
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubGitRefObjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGitRefObjectBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitRefObjectBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitRefObject build() {
        return new GitHubGitRefObject(type, sha, url);
    }
}
