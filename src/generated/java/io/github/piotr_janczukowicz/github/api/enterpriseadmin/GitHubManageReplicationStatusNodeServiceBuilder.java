package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageReplicationStatusNodeServiceBuilder {

    private GitHubManageReplicationStatusIndicator status;
    private String name;
    private String details;

    private GitHubManageReplicationStatusNodeServiceBuilder() {}

    public static GitHubManageReplicationStatusNodeServiceBuilder builder() {
        return new GitHubManageReplicationStatusNodeServiceBuilder();
    }

    public static GitHubManageReplicationStatusNodeServiceBuilder builder(final GitHubManageReplicationStatusNodeService from) {
        return new GitHubManageReplicationStatusNodeServiceBuilder()
                .status(from.status())
                .name(from.name())
                .details(from.details());
    }

    public GitHubManageReplicationStatusNodeServiceBuilder status(final GitHubManageReplicationStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageReplicationStatusNodeServiceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManageReplicationStatusNodeServiceBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public GitHubManageReplicationStatusNodeService build() {
        return new GitHubManageReplicationStatusNodeService(status, name, details);
    }
}
