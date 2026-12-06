package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageReplicationStatusNodeBuilder {

    private String hostname;
    private GitHubManageReplicationStatusIndicator status;
    private List<GitHubManageReplicationStatusNodeService> services;

    private GitHubManageReplicationStatusNodeBuilder() {}

    public static GitHubManageReplicationStatusNodeBuilder builder() {
        return new GitHubManageReplicationStatusNodeBuilder();
    }

    public static GitHubManageReplicationStatusNodeBuilder builder(final GitHubManageReplicationStatusNode from) {
        return new GitHubManageReplicationStatusNodeBuilder()
                .hostname(from.hostname())
                .status(from.status())
                .services(from.services());
    }

    public GitHubManageReplicationStatusNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageReplicationStatusNodeBuilder status(final GitHubManageReplicationStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageReplicationStatusNodeBuilder services(final List<GitHubManageReplicationStatusNodeService> services) {
        this.services = services;
        return this;
    }

    public GitHubManageReplicationStatusNode build() {
        return new GitHubManageReplicationStatusNode(hostname, status, services);
    }
}
