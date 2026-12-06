package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubGistCommitBuilder {

    private String url;
    private String version;
    private GitHubSimpleUser user;
    private GitHubGistCommitChangeStatus changeStatus;
    private Instant committedAt;

    private GitHubGistCommitBuilder() {}

    public static GitHubGistCommitBuilder builder() {
        return new GitHubGistCommitBuilder();
    }

    public static GitHubGistCommitBuilder builder(final GitHubGistCommit from) {
        return new GitHubGistCommitBuilder()
                .url(from.url())
                .version(from.version())
                .user(from.user())
                .changeStatus(from.changeStatus())
                .committedAt(from.committedAt());
    }

    public GitHubGistCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGistCommitBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubGistCommitBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubGistCommitBuilder changeStatus(final GitHubGistCommitChangeStatus changeStatus) {
        this.changeStatus = changeStatus;
        return this;
    }

    public GitHubGistCommitBuilder committedAt(final Instant committedAt) {
        this.committedAt = committedAt;
        return this;
    }

    public GitHubGistCommit build() {
        return new GitHubGistCommit(url, version, user, changeStatus, committedAt);
    }
}
