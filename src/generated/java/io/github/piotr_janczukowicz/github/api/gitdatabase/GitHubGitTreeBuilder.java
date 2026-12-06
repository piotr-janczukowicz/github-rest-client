package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGitTreeBuilder {

    private String sha;
    private String url;
    private boolean truncated;
    private List<GitHubGitTreeEntry> tree;

    private GitHubGitTreeBuilder() {}

    public static GitHubGitTreeBuilder builder() {
        return new GitHubGitTreeBuilder();
    }

    public static GitHubGitTreeBuilder builder(final GitHubGitTree from) {
        return new GitHubGitTreeBuilder()
                .sha(from.sha())
                .url(from.url())
                .truncated(from.truncated())
                .tree(from.tree());
    }

    public GitHubGitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitTreeBuilder truncated(final boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubGitTreeBuilder tree(final List<GitHubGitTreeEntry> tree) {
        this.tree = tree;
        return this;
    }

    public GitHubGitTree build() {
        return new GitHubGitTree(sha, url, truncated, tree);
    }
}
