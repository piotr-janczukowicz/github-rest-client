package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListCommitsFilterBuilder {

    private String sha;
    private String path;
    private String author;
    private String committer;
    private Instant since;
    private Instant until;

    private GitHubListCommitsFilterBuilder() {}

    public static GitHubListCommitsFilterBuilder builder() {
        return new GitHubListCommitsFilterBuilder();
    }

    public static GitHubListCommitsFilterBuilder builder(final GitHubListCommitsFilter from) {
        return new GitHubListCommitsFilterBuilder()
                .sha(from.sha())
                .path(from.path())
                .author(from.author())
                .committer(from.committer())
                .since(from.since())
                .until(from.until());
    }

    public GitHubListCommitsFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubListCommitsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubListCommitsFilterBuilder author(final String author) {
        this.author = author;
        return this;
    }

    public GitHubListCommitsFilterBuilder committer(final String committer) {
        this.committer = committer;
        return this;
    }

    public GitHubListCommitsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListCommitsFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubListCommitsFilter build() {
        return new GitHubListCommitsFilter(sha, path, author, committer, since, until);
    }
}
