package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitTreeEntryBuilder {

    private String path;
    private String mode;
    private String type;
    private String sha;
    private Long size;
    private String url;

    private GitHubGitTreeEntryBuilder() {}

    public static GitHubGitTreeEntryBuilder builder() {
        return new GitHubGitTreeEntryBuilder();
    }

    public static GitHubGitTreeEntryBuilder builder(final GitHubGitTreeEntry from) {
        return new GitHubGitTreeEntryBuilder()
                .path(from.path())
                .mode(from.mode())
                .type(from.type())
                .sha(from.sha())
                .size(from.size())
                .url(from.url());
    }

    public GitHubGitTreeEntryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubGitTreeEntryBuilder mode(final String mode) {
        this.mode = mode;
        return this;
    }

    public GitHubGitTreeEntryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGitTreeEntryBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitTreeEntryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubGitTreeEntryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitTreeEntry build() {
        return new GitHubGitTreeEntry(path, mode, type, sha, size, url);
    }
}
