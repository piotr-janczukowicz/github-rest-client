package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitCommitTreeBuilder {

    private String sha;
    private String url;

    private GitHubGitCommitTreeBuilder() {}

    public static GitHubGitCommitTreeBuilder builder() {
        return new GitHubGitCommitTreeBuilder();
    }

    public static GitHubGitCommitTreeBuilder builder(final GitHubGitCommitTree from) {
        return new GitHubGitCommitTreeBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubGitCommitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitCommitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitCommitTree build() {
        return new GitHubGitCommitTree(sha, url);
    }
}
