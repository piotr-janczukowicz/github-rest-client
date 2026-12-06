package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitTagObjectBuilder {

    private String sha;
    private String type;
    private String url;

    private GitHubGitTagObjectBuilder() {}

    public static GitHubGitTagObjectBuilder builder() {
        return new GitHubGitTagObjectBuilder();
    }

    public static GitHubGitTagObjectBuilder builder(final GitHubGitTagObject from) {
        return new GitHubGitTagObjectBuilder()
                .sha(from.sha())
                .type(from.type())
                .url(from.url());
    }

    public GitHubGitTagObjectBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitTagObjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGitTagObjectBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitTagObject build() {
        return new GitHubGitTagObject(sha, type, url);
    }
}
