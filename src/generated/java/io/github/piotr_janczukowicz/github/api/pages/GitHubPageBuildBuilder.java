package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPageBuildBuilder {

    private String url;
    private String status;
    private GitHubPageBuildError error;
    private GitHubSimpleUser pusher;
    private String commit;
    private int duration;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubPageBuildBuilder() {}

    public static GitHubPageBuildBuilder builder() {
        return new GitHubPageBuildBuilder();
    }

    public static GitHubPageBuildBuilder builder(final GitHubPageBuild from) {
        return new GitHubPageBuildBuilder()
                .url(from.url())
                .status(from.status())
                .error(from.error())
                .pusher(from.pusher())
                .commit(from.commit())
                .duration(from.duration())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubPageBuildBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPageBuildBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubPageBuildBuilder error(final GitHubPageBuildError error) {
        this.error = error;
        return this;
    }

    public GitHubPageBuildBuilder pusher(final GitHubSimpleUser pusher) {
        this.pusher = pusher;
        return this;
    }

    public GitHubPageBuildBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubPageBuildBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }

    public GitHubPageBuildBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPageBuildBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPageBuild build() {
        return new GitHubPageBuild(url, status, error, pusher, commit, duration, createdAt, updatedAt);
    }
}
