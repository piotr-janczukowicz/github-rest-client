package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageVersionBuilder {

    private String hostname;
    private GitHubManageVersionVersion version;

    private GitHubManageVersionBuilder() {}

    public static GitHubManageVersionBuilder builder() {
        return new GitHubManageVersionBuilder();
    }

    public static GitHubManageVersionBuilder builder(final GitHubManageVersion from) {
        return new GitHubManageVersionBuilder()
                .hostname(from.hostname())
                .version(from.version());
    }

    public GitHubManageVersionBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageVersionBuilder version(final GitHubManageVersionVersion version) {
        this.version = version;
        return this;
    }

    public GitHubManageVersion build() {
        return new GitHubManageVersion(hostname, version);
    }
}
